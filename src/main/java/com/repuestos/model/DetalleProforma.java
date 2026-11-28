package com.repuestos.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.*;

@Entity
@Table(name = "detalle_proforma")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleProforma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_detalle_proforma")
    private Long idDetalleProforma;

    @ManyToOne
    @JoinColumn(name="id_proforma")
    @JsonBackReference("proforma-detalles")
    private Proforma proforma;

    @ManyToOne
    @JoinColumn(name="id_producto")
    private Producto producto;

    @Column(name="cantidad")
    private Integer cantidad;

    @Column(name="precio_unitario")
    private java.math.BigDecimal precioUnitario;

    @Column(name="subtotal")
    private java.math.BigDecimal subtotal;

}
