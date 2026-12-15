package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final Long idPedido;
    private final Cliente cliente;
    private final Sucursal sucursal;
    private final Usuario cajero;
    private final String canalPedido;
    private final String estadoPedido;
    private final LocalDateTime fechaPedido;
    private final BigDecimal total;
    private final List<DetallePedido> detalles;

    public Pedido(Long idPedido, Cliente cliente, Sucursal sucursal, Usuario cajero, String canalPedido,
                  String estadoPedido, LocalDateTime fechaPedido, BigDecimal total, List<DetallePedido> detalles) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.sucursal = sucursal;
        this.cajero = cajero;
        this.canalPedido = canalPedido;
        this.estadoPedido = (estadoPedido == null || estadoPedido.isBlank()) ? "RECIBIDO" : estadoPedido;
        this.fechaPedido = (fechaPedido == null) ? LocalDateTime.now() : fechaPedido;
        this.total = (total == null) ? BigDecimal.ZERO : total;
        this.detalles = (detalles == null) ? new ArrayList<>() : detalles;
    }

    public Long getIdPedido() { return idPedido; }
    public Cliente getCliente() { return cliente; }
    public Sucursal getSucursal() { return sucursal; }
    public Usuario getCajero() { return cajero; }
    public String getCanalPedido() { return canalPedido; }
    public String getEstadoPedido() { return estadoPedido; }
    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public BigDecimal getTotal() { return total; }
    public List<DetallePedido> getDetalles() { return detalles; }
}