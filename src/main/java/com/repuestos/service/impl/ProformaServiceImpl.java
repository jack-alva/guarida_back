package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.Proforma;
import com.repuestos.model.DetalleProforma;
import com.repuestos.model.EstadoProforma;
import com.repuestos.model.Producto;
import com.repuestos.model.Usuario;
import com.repuestos.dto.request.DetalleProformaRequest;
import com.repuestos.repository.ProformaRepository;
import com.repuestos.repository.DetalleProformaRepository;
import com.repuestos.repository.EstadoProformaRepository;
import com.repuestos.repository.ProductoRepository;
import com.repuestos.repository.UsuarioRepository;
import com.repuestos.exception.BadRequestException;
import com.repuestos.service.ProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.LinkedHashMap;

@Service
@RequiredArgsConstructor
public class ProformaServiceImpl implements ProformaService {

    private final ProformaRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final EstadoProformaRepository estadoRepository;
    private final ProductoRepository productoRepository;
    private final DetalleProformaRepository detalleRepository;

    @Override
    @Transactional
    public List<Proforma> findAll() {
        List<Proforma> proformas = repository.findAllByOrderByFechaEmisionDesc();
        vencerReservas(proformas);
        return repository.findAllByOrderByFechaEmisionDesc();
    }

    @Override
    @Transactional
    public List<Proforma> findForUser(String correo, boolean personal) {
        if (personal) return findAll();
        List<Proforma> proformas = repository.findByUsuario_CorreoOrderByFechaEmisionDesc(correo);
        vencerReservas(proformas);
        return repository.findByUsuario_CorreoOrderByFechaEmisionDesc(correo);
    }

    @Override
    @Transactional
    public Proforma findByCodigo(String codigo) {
        Proforma proforma = repository.findWithDetailsByCodigo(codigo)
                .orElseThrow(() -> new BadRequestException("No se encontró la proforma solicitada."));
        vencerReservas(List.of(proforma));
        return repository.findWithDetailsByCodigo(codigo).orElse(proforma);
    }

    @Override
    @Transactional
    public Proforma reservar(String correo, List<DetalleProformaRequest> lineas, String vehiculoCliente, String whatsapp) {
        if (lineas == null || lineas.isEmpty()) throw new BadRequestException("Agrega al menos un producto para reservar.");
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new BadRequestException("No se encontró el usuario autenticado."));
        EstadoProforma estado = estadoRepository.findByNombre("PENDIENTE")
                .orElseThrow(() -> new BadRequestException("No está configurado el estado PENDIENTE."));

        Map<Long, Integer> cantidades = new LinkedHashMap<>();
        for (DetalleProformaRequest linea : lineas) {
            if (linea.getProductoId() == null || linea.getCantidad() == null || linea.getCantidad() < 1)
                throw new BadRequestException("Revisa el producto y la cantidad de la reserva.");
            cantidades.merge(linea.getProductoId(), linea.getCantidad(), Integer::sum);
        }
        BigDecimal subtotal = BigDecimal.ZERO;
        List<DetalleProforma> detalles = new ArrayList<>();
        for (Map.Entry<Long, Integer> linea : cantidades.entrySet()) {
            Producto producto = productoRepository.findByIdForUpdate(linea.getKey())
                    .orElseThrow(() -> new BadRequestException("Uno de los productos ya no está disponible."));
            int disponibles = (producto.getStockActual() == null ? 0 : producto.getStockActual())
                    - (producto.getStockReservado() == null ? 0 : producto.getStockReservado());
            if (linea.getValue() > disponibles)
                throw new BadRequestException("No hay stock suficiente de " + producto.getNombre() + ".");
            BigDecimal precio = producto.getPrecioVenta() == null ? BigDecimal.ZERO : producto.getPrecioVenta();
            BigDecimal importe = precio.multiply(BigDecimal.valueOf(linea.getValue())).setScale(2, RoundingMode.HALF_UP);
            subtotal = subtotal.add(importe);
            detalles.add(DetalleProforma.builder().producto(producto).cantidad(linea.getValue())
                    .precioUnitario(precio).subtotal(importe).build());
            producto.setStockReservado((producto.getStockReservado() == null ? 0 : producto.getStockReservado()) + linea.getValue());
            productoRepository.save(producto);
        }

        subtotal = subtotal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal igv = subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        Proforma proforma = Proforma.builder().codigo("PRO-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase())
                .usuario(usuario).estadoProforma(estado).fechaVencimientoReserva(LocalDateTime.now().plusHours(48))
                .subtotal(subtotal).igv(igv).total(subtotal.add(igv))
                .vehiculoCliente(vehiculoCliente == null || vehiculoCliente.isBlank() ? null : vehiculoCliente.trim())
                .whatsapp(whatsapp == null || whatsapp.isBlank() ? null : whatsapp.trim()).build();
        proforma = repository.save(proforma);
        for (DetalleProforma detalle : detalles) detalle.setProforma(proforma);
        detalleRepository.saveAll(detalles);
        return repository.findWithDetailsByIdProforma(proforma.getIdProforma()).orElse(proforma);
    }

    @Override
    @Transactional
    public Proforma actualizarEstado(Long id, String nombreEstado) {
        Proforma proforma = repository.findWithDetailsByIdProforma(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proforma", id));
        EstadoProforma nuevoEstado = estadoRepository.findByNombre(nombreEstado)
                .orElseThrow(() -> new BadRequestException("El estado indicado no existe."));
        String anterior = proforma.getEstadoProforma() == null ? "" : proforma.getEstadoProforma().getNombre();
        boolean reservaActiva = List.of("PENDIENTE", "PREPARANDO", "LISTO_PARA_RECOGER").contains(anterior);
        if (reservaActiva && ("CANCELADO".equals(nombreEstado) || "VENCIDO".equals(nombreEstado)
                || "ENTREGADO".equals(nombreEstado))) {
            for (DetalleProforma detalle : proforma.getDetalles()) {
                Producto producto = detalle.getProducto();
                producto.setStockReservado(Math.max(0, (producto.getStockReservado() == null ? 0 : producto.getStockReservado()) - detalle.getCantidad()));
                if ("ENTREGADO".equals(nombreEstado)) {
                    producto.setStockActual(Math.max(0, (producto.getStockActual() == null ? 0 : producto.getStockActual()) - detalle.getCantidad()));
                }
                productoRepository.save(producto);
            }
        }
        proforma.setEstadoProforma(nuevoEstado);
        return repository.save(proforma);
    }

    private void vencerReservas(List<Proforma> proformas) {
        LocalDateTime ahora = LocalDateTime.now();
        for (Proforma proforma : proformas) {
            if (proforma.getFechaVencimientoReserva() != null
                    && proforma.getFechaVencimientoReserva().isBefore(ahora)
                    && proforma.getEstadoProforma() != null
                    && List.of("PENDIENTE", "PREPARANDO", "LISTO_PARA_RECOGER").contains(proforma.getEstadoProforma().getNombre())) {
                actualizarEstado(proforma.getIdProforma(), "VENCIDO");
            }
        }
    }

    @Override
    @NonNull
    @Transactional
    public Proforma findById(@NonNull Long id) {
        Proforma proforma = repository.findWithDetailsByIdProforma(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proforma", id));
        vencerReservas(List.of(proforma));
        proforma = repository.findWithDetailsByIdProforma(id).orElse(proforma);
        return java.util.Objects.requireNonNull(proforma);
    }

    @Override
    public Proforma save(@NonNull Proforma entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
