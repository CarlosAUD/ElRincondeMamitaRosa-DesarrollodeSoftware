package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.math.BigDecimal;

public class DetallePedido {
    private final Long idDetalle;
    private final Pedido pedido;
    private final ProductoMenu productoMenu;
    private final int cantidad;
    private final BigDecimal precioUnitario;
    private final String notasCocina;

    public DetallePedido(Long idDetalle, Pedido pedido, ProductoMenu productoMenu, int cantidad,
                         BigDecimal precioUnitario, String notasCocina) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        this.idDetalle = idDetalle;
        this.pedido = pedido;
        this.productoMenu = productoMenu;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.notasCocina = notasCocina;
    }

    public Long getIdDetalle() { return idDetalle; }
    public Pedido getPedido() { return pedido; }
    public ProductoMenu getProductoMenu() { return productoMenu; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public String getNotasCocina() { return notasCocina; }
}