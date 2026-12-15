package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

public class Sucursal {
    private final Long idSucursal;
    private final String nombre;
    private final String zonaSector;
    private final String direccion;
    private final String telefono;
    private final boolean activa;

    public Sucursal(Long idSucursal, String nombre, String zonaSector, String direccion, String telefono, boolean activa) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la sucursal es obligatorio");
        }
        this.idSucursal = idSucursal;
        this.nombre = nombre;
        this.zonaSector = zonaSector;
        this.direccion = direccion;
        this.telefono = telefono;
        this.activa = activa;
    }

    public Long getIdSucursal() { return idSucursal; }
    public String getNombre() { return nombre; }
    public String getZonaSector() { return zonaSector; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public boolean isActiva() { return activa; }
}