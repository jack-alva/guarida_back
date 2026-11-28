package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "modelo_vehiculo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModeloVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_modelo_vehiculo")
    private Long idModeloVehiculo;

    @ManyToOne
    @JoinColumn(name="id_marca_vehiculo")
    private MarcaVehiculo marcaVehiculo;

    @Column(name="nombre_modelo")
    private String nombreModelo;

}
