package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "categorias_menu")
public class CategoriaMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    @Column(nullable = false, unique = true, length = 80)
    private String nombre;

    @Column(name = "area_preparacion", nullable = false, length = 40)
    private String areaPreparacion;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    private List<ProductoMenu> productos = new ArrayList<>();
}