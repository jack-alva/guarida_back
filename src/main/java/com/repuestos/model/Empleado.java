package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

/** Ficha laboral vinculada uno a uno con la cuenta de usuario del trabajador. */
@Entity
@Table(name = "empleado")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_empleado")
    private Long idEmpleado;

    @OneToOne
    @JoinColumn(name="id_usuario", unique = true, nullable = false)
    private Usuario usuario;

    @Column(name="codigo_empleado", unique = true, nullable = false)
    private String codigoEmpleado;

    @Column(name="fecha_ingreso")
    private java.time.LocalDate fechaIngreso;

    @Column(name="activo", nullable = false)
    private Boolean activo;

}
