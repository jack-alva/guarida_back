package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "marca_repuesto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MarcaRepuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_marca_repuesto")
    private Long idMarcaRepuesto;

    @Column(name="nombre", unique = true)
    private String nombre;

}
