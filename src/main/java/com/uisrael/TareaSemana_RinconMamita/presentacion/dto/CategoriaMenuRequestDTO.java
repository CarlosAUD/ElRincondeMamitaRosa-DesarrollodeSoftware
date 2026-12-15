package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaMenuRequestDTO {
    @NotBlank
    private String nombre;
    @NotBlank
    private String areaPreparacion;
}