package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SucursalRequestDTO {
    @NotBlank
    private String nombre;
    @NotBlank
    private String zonaSector;
    @NotBlank
    private String direccion;
    @NotBlank
    private String telefono;
    private boolean activa = true;
}