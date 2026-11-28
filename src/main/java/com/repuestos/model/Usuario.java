package com.repuestos.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

/** Cuenta de acceso; password_hash almacena únicamente el resultado de BCrypt. */
@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_usuario")
    private Long idUsuario;

    @ManyToOne
    @JoinColumn(name="id_rol", nullable = false)
    private Rol rol;

    @Column(name="nombre", nullable = false)
    private String nombre;

    @Column(name="apellido", nullable = false)
    private String apellido;

    @Column(name="correo", nullable = false, unique = true)
    private String correo;

    @Column(name="password_hash", nullable = false)
    @JsonIgnore
    private String passwordHash;

    @Column(name="dni")
    private String dni;

    @Column(name="telefono")
    private String telefono;

    @Column(name="fecha_registro", insertable = false, updatable = false)
    @org.hibernate.annotations.ColumnDefault("CURRENT_TIMESTAMP(6)")
    @org.hibernate.annotations.Generated(event = org.hibernate.generator.EventType.INSERT)
    private java.time.LocalDateTime fechaRegistro;

}
