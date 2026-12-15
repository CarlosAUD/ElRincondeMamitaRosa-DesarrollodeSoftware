package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.math.BigDecimal;

public class ProductoMenu {
    private final Long idProductoMenu;
    private final CategoriaMenu categoria;
    private final String nombre;
    private final String descripcion;
    private final BigDecimal precioVenta;
    private final int tiempoPrepMin;
    private final boolean disponible;

    public ProductoMenu(Long idProductoMenu, CategoriaMenu categoria, String nombre, String descripcion,
                        BigDecimal precioVenta, int tiempoPrepMin, boolean disponible) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (precioVenta == null || precioVenta.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio de venta no puede ser negativo");
        }
        this.idProductoMenu = idProductoMenu;
        this.categoria = categoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.tiempoPrepMin = tiempoPrepMin;
        this.disponible = disponible;
    }

    public Long getIdProductoMenu() { return idProductoMenu; }
    public CategoriaMenu getCategoria() { return categoria; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecioVenta() { return precioVenta; }
    public int getTiempoPrepMin() { return tiempoPrepMin; }
    public boolean isDisponible() { return disponible; }
}