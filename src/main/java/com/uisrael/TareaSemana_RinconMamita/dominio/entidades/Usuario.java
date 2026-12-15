package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

import java.time.LocalDateTime;

public class Usuario {
    private final Long idUsuario;
    private final Rol rol;
    private final Sucursal sucursal;
    private final String nombreCompleto;
    private final String correo;
    private final String passwordHash;
    private final boolean estado;
    private final LocalDateTime fechaCreacion;

    public Usuario(Long idUsuario, Rol rol, Sucursal sucursal, String nombreCompleto, String correo,
                   String passwordHash, boolean estado, LocalDateTime fechaCreacion) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio");
        }
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Correo inválido");
        }
        this.idUsuario = idUsuario;
        this.rol = rol;
        this.sucursal = sucursal;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.estado = estado;
        this.fechaCreacion = (fechaCreacion == null) ? LocalDateTime.now() : fechaCreacion;
    }

    public Long getIdUsuario() { return idUsuario; }
    public Rol getRol() { return rol; }
    public Sucursal getSucursal() { return sucursal; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getPasswordHash() { return passwordHash; }
    public boolean isEstado() { return estado; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
}