package com.uisrael.TareaSemana_RinconMamita.dominio.entidades;

public class CategoriaMenu {
    private final Long idCategoria;
    private final String nombre;
    private final String areaPreparacion;

    public CategoriaMenu(Long idCategoria, String nombre, String areaPreparacion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio");
        }
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.areaPreparacion = areaPreparacion;
    }

    public Long getIdCategoria() { return idCategoria; }
    public String getNombre() { return nombre; }
    public String getAreaPreparacion() { return areaPreparacion; }
}