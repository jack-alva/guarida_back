package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estado_orden_compra")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstadoOrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_estado_orden")
    private Long idEstadoOrden;

    @Column(name="nombre")
    private String nombre;

}
