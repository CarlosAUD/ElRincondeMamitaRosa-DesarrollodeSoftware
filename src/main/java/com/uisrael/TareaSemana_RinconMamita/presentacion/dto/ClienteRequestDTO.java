package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {
    @NotBlank
    private String identificacion;
    @NotBlank
    private String nombreRazon;
    @NotBlank
    private String tipoCliente;
    private String segmentoFrecuencia;
    @NotBlank
    private String telefono;
    @NotBlank
    private String direccion;
    @NotBlank
    private String referenciaZona;
}