package com.repuestos.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

@Entity
@Table(name = "proforma")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proforma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_proforma")
    private Long idProforma;

    @Column(name="codigo", unique = true)
    private String codigo;

    @ManyToOne
    @JoinColumn(name="id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name="id_estado_proforma")
    private EstadoProforma estadoProforma;

    @Column(name="fecha_emision", insertable = false, updatable = false)
    @org.hibernate.annotations.ColumnDefault("CURRENT_TIMESTAMP(6)")
    @org.hibernate.annotations.Generated(event = org.hibernate.generator.EventType.INSERT)
    private java.time.LocalDateTime fechaEmision;

    @Column(name="fecha_vencimiento_reserva")
    private java.time.LocalDateTime fechaVencimientoReserva;

    @Column(name="subtotal")
    private java.math.BigDecimal subtotal;

    @Column(name="igv")
    private java.math.BigDecimal igv;

    @Column(name="total")
    private java.math.BigDecimal total;

    @Column(name="vehiculo_cliente")
    private String vehiculoCliente;

    @Column(name="whatsapp")
    private String whatsapp;

    @OneToMany(mappedBy = "proforma", fetch = FetchType.LAZY)
    @JsonManagedReference("proforma-detalles")
    @Builder.Default
    private java.util.List<DetalleProforma> detalles = new java.util.ArrayList<>();

}
