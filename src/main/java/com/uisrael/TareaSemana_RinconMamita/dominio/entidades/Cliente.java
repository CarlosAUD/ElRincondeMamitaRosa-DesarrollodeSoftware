package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

public class Cliente {
    private final Long idCliente;
    private final String identificacion;
    private final String nombreRazon;
    private final String tipoCliente;
    private final String segmentoFrecuencia;
    private final String telefono;
    private final String direccion;
    private final String referenciaZona;

    public Cliente(Long idCliente, String identificacion, String nombreRazon, String tipoCliente,
                   String segmentoFrecuencia, String telefono, String direccion, String referenciaZona) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La identificación es obligatoria");
        }
        if (nombreRazon == null || nombreRazon.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre o razón social es obligatorio");
        }
        this.idCliente = idCliente;
        this.identificacion = identificacion;
        this.nombreRazon = nombreRazon;
        this.tipoCliente = tipoCliente;
        this.segmentoFrecuencia = (segmentoFrecuencia == null || segmentoFrecuencia.isBlank()) ? "NUEVO" : segmentoFrecuencia;
        this.telefono = telefono;
        this.direccion = direccion;
        this.referenciaZona = referenciaZona;
    }

    public Long getIdCliente() { return idCliente; }
    public String getIdentificacion() { return identificacion; }
    public String getNombreRazon() { return nombreRazon; }
    public String getTipoCliente() { return tipoCliente; }
    public String getSegmentoFrecuencia() { return segmentoFrecuencia; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public String getReferenciaZona() { return referenciaZona; }
}