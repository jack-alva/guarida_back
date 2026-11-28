package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comprobante_pago")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComprobantePago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_comprobante")
    private Long idComprobante;

    @ManyToOne
    @JoinColumn(name="id_proforma")
    private Proforma proforma;

    @ManyToOne
    @JoinColumn(name="id_empleado_cajero")
    private Empleado empleadoCajero;

    @ManyToOne
    @JoinColumn(name="id_tipo_comprobante")
    private TipoComprobante tipoComprobante;

    @ManyToOne
    @JoinColumn(name="id_metodo_pago")
    private MetodoPago metodoPago;

    @Column(name="numero_comprobante")
    private String numeroComprobante;

    @Column(name="fecha_pago", insertable = false, updatable = false)
    @org.hibernate.annotations.ColumnDefault("CURRENT_TIMESTAMP(6)")
    @org.hibernate.annotations.Generated(event = org.hibernate.generator.EventType.INSERT)
    private java.time.LocalDateTime fechaPago;

    @Column(name="monto_total_pagado")
    private java.math.BigDecimal montoTotalPagado;

}
