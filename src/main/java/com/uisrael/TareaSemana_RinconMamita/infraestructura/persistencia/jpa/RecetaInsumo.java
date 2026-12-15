package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "receta_insumos")
public class RecetaInsumo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_receta")
    private Long idReceta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto_menu", nullable = false)
    private ProductoMenu productoMenu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote_insumo", nullable = false)
    private InsumoLote insumoLote;

    @Column(name = "cantidad_requerida", nullable = false, precision = 10, scale = 2)
    private BigDecimal cantidadRequerida;
}