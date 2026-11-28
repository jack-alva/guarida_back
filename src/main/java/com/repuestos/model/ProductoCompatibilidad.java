package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producto_compatibilidad")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoCompatibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_compatibilidad")
    private Long idCompatibilidad;

    @ManyToOne
    @JoinColumn(name="id_producto")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name="id_modelo_vehiculo")
    private ModeloVehiculo modeloVehiculo;

}
