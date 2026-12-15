package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.math.BigDecimal;

public class RecetaInsumo {
    private final Long idReceta;
    private final ProductoMenu productoMenu;
    private final InsumoLote insumoLote;
    private final BigDecimal cantidadRequerida;

    public RecetaInsumo(Long idReceta, ProductoMenu productoMenu, InsumoLote insumoLote, BigDecimal cantidadRequerida) {
        if (cantidadRequerida == null || cantidadRequerida.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La cantidad requerida debe ser mayor a cero");
        }
        this.idReceta = idReceta;
        this.productoMenu = productoMenu;
        this.insumoLote = insumoLote;
        this.cantidadRequerida = cantidadRequerida;
    }

    public Long getIdReceta() { return idReceta; }
    public ProductoMenu getProductoMenu() { return productoMenu; }
    public InsumoLote getInsumoLote() { return insumoLote; }
    public BigDecimal getCantidadRequerida() { return cantidadRequerida; }
}