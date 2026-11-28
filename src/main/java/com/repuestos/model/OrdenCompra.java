package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orden_compra")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_orden_compra")
    private Long idOrdenCompra;

    @Column(name="codigo_orden", unique = true)
    private String codigoOrden;

    @ManyToOne
    @JoinColumn(name="id_proveedor")
    private Proveedor proveedor;

    @ManyToOne
    @JoinColumn(name="id_empleado")
    private Empleado empleado;

    @ManyToOne
    @JoinColumn(name="id_estado_orden")
    private EstadoOrdenCompra estadoOrdenCompra;

    @Column(name="fecha_emision", insertable = false, updatable = false)
    @org.hibernate.annotations.ColumnDefault("CURRENT_TIMESTAMP(6)")
    @org.hibernate.annotations.Generated(event = org.hibernate.generator.EventType.INSERT)
    private java.time.LocalDateTime fechaEmision;

    @Column(name="fecha_recepcion")
    private java.time.LocalDateTime fechaRecepcion;

    @Column(name="total_compra")
    private java.math.BigDecimal totalCompra;

}
