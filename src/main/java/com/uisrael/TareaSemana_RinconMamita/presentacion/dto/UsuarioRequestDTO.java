package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UsuarioRequestDTO {
    @NotNull
    private Long idRol;
    private Long idSucursal;
    @NotBlank
    private String nombreCompleto;
    @Email
    @NotBlank
    private String correo;
    @NotBlank
    private String passwordHash;
    private boolean estado = true;
}