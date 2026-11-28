package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipo_comprobante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoComprobante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_tipo_comprobante")
    private Long idTipoComprobante;

    @Column(name="nombre")
    private String nombre;

}
