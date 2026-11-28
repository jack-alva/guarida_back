package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Proforma;
import com.repuestos.dto.request.DetalleProformaRequest;
import java.util.List;

public interface ProformaService {
    List<Proforma> findAll();
    List<Proforma> findForUser(String correo, boolean personal);
    Proforma findByCodigo(String codigo);
    Proforma reservar(String correo, List<DetalleProformaRequest> detalles, String vehiculoCliente, String whatsapp);
    Proforma actualizarEstado(Long id, String nombreEstado);
    @NonNull Proforma findById(@NonNull Long id);
    Proforma save(@NonNull Proforma entity);
    void deleteById(@NonNull Long id);
}
