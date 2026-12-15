package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InsumoLote {
    private final Long idLoteInsumo;
    private final Sucursal sucursal;
    private final Proveedor proveedor;
    private final String nombreInsumo;
    private final String unidadMedida;
    private final LocalDate fechaCaducidad;
    private final BigDecimal stockActual;
    private final BigDecimal stockMinimo;

    public InsumoLote(Long idLoteInsumo, Sucursal sucursal, Proveedor proveedor, String nombreInsumo,
                      String unidadMedida, LocalDate fechaCaducidad, BigDecimal stockActual, BigDecimal stockMinimo) {
        if (nombreInsumo == null || nombreInsumo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del insumo es obligatorio");
        }
        this.idLoteInsumo = idLoteInsumo;
        this.sucursal = sucursal;
        this.proveedor = proveedor;
        this.nombreInsumo = nombreInsumo;
        this.unidadMedida = unidadMedida;
        this.fechaCaducidad = fechaCaducidad;
        this.stockActual = stockActual;
        this.stockMinimo = (stockMinimo == null) ? new BigDecimal("5.00") : stockMinimo;
    }

    public Long getIdLoteInsumo() { return idLoteInsumo; }
    public Sucursal getSucursal() { return sucursal; }
    public Proveedor getProveedor() { return proveedor; }
    public String getNombreInsumo() { return nombreInsumo; }
    public String getUnidadMedida() { return unidadMedida; }
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public BigDecimal getStockActual() { return stockActual; }
    public BigDecimal getStockMinimo() { return stockMinimo; }
}