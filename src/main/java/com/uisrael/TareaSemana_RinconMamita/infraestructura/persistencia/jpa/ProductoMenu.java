package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "productos_menu")
public class ProductoMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto_menu")
    private Long idProductoMenu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria", nullable = false)
    private CategoriaMenu categoria;

    @Column(nullable = false, length = 120)
    private String nombre;

    private String descripcion;

    @Column(name = "precio_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioVenta;

    @Column(name = "tiempo_prep_min", nullable = false)
    private int tiempoPrepMin = 15;

    @Column(nullable = false)
    private boolean disponible = true;
}