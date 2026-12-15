package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProveedorRequestDTO {
    @NotBlank
    private String razonSocial;
    @NotBlank
    private String ruc;
    private String telefono;
    private String correoContacto;
}