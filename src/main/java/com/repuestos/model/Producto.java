package com.repuestos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_producto")
    private Long idProducto;

    @Column(name="codigo")
    private String codigo;

    @Column(name="nombre")
    private String nombre;

    @Column(name="descripcion")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name="id_categoria")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name="id_marca_repuesto")
    private MarcaRepuesto marcaRepuesto;

    @ManyToOne
    @JoinColumn(name="id_proveedor")
    private Proveedor proveedor;

    @Column(name="precio_venta")
    private java.math.BigDecimal precioVenta;

    @Column(name="stock_actual")
    private Integer stockActual;

    @Column(name="stock_reservado")
    private Integer stockReservado;

    @Column(name="imagen_url")
    private String imagenUrl;

    /** Ficha técnica en JSON: número de parte, medidas y datos que muestra el catálogo. */
    @Column(name="especificaciones", columnDefinition = "TEXT")
    private String especificaciones;

}
