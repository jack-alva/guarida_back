package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

/** Rol persistido en la tabla rol y asociado a cada usuario mediante id_rol. */
@Entity
@Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_rol")
    private Long idRol;

    @Column(name="nombre", unique = true, nullable = false)
    private String nombre;

}
