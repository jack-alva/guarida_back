package com.repuestos.repository;

import com.repuestos.model.Proforma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProformaRepository extends JpaRepository<Proforma, Long> {
    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "estadoProforma", "detalles", "detalles.producto", "detalles.producto.categoria", "detalles.producto.marcaRepuesto", "detalles.producto.proveedor"})
    List<Proforma> findAllByOrderByFechaEmisionDesc();

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "estadoProforma", "detalles", "detalles.producto", "detalles.producto.categoria", "detalles.producto.marcaRepuesto", "detalles.producto.proveedor"})
    List<Proforma> findByUsuario_CorreoOrderByFechaEmisionDesc(String correo);

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "estadoProforma", "detalles", "detalles.producto", "detalles.producto.categoria", "detalles.producto.marcaRepuesto", "detalles.producto.proveedor"})
    Optional<Proforma> findWithDetailsByIdProforma(Long idProforma);

    @EntityGraph(attributePaths = {"usuario", "usuario.rol", "estadoProforma", "detalles", "detalles.producto", "detalles.producto.categoria", "detalles.producto.marcaRepuesto", "detalles.producto.proveedor"})
    Optional<Proforma> findWithDetailsByCodigo(String codigo);
}
