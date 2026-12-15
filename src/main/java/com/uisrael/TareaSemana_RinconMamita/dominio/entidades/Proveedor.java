package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

public class Proveedor {
    private final Long idProveedor;
    private final String razonSocial;
    private final String ruc;
    private final String telefono;
    private final String correoContacto;

    public Proveedor(Long idProveedor, String razonSocial, String ruc, String telefono, String correoContacto) {
        if (razonSocial == null || razonSocial.trim().isEmpty()) {
            throw new IllegalArgumentException("La razón social es obligatoria");
        }
        if (ruc == null || ruc.length() < 10) {
            throw new IllegalArgumentException("RUC inválido");
        }
        this.idProveedor = idProveedor;
        this.razonSocial = razonSocial;
        this.ruc = ruc;
        this.telefono = telefono;
        this.correoContacto = correoContacto;
    }

    public Long getIdProveedor() { return idProveedor; }
    public String getRazonSocial() { return razonSocial; }
    public String getRuc() { return ruc; }
    public String getTelefono() { return telefono; }
    public String getCorreoContacto() { return correoContacto; }
}