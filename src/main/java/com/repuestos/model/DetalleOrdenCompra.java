package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_orden_compra")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleOrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_detalle_orden")
    private Long idDetalleOrden;

    @ManyToOne
    @JoinColumn(name="id_orden_compra")
    private OrdenCompra ordenCompra;

    @ManyToOne
    @JoinColumn(name="id_producto")
    private Producto producto;

    @Column(name="cantidad")
    private Integer cantidad;

    @Column(name="costo_unitario")
    private java.math.BigDecimal costoUnitario;

    @Column(name="subtotal")
    private java.math.BigDecimal subtotal;

}
