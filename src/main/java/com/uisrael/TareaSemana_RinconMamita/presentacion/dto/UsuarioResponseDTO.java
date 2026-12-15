package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UsuarioResponseDTO {
    private Long idUsuario;
    private RolResponseDTO rol;
    private SucursalResponseDTO sucursal;
    private String nombreCompleto;
    private String correo;
    private boolean estado;
    private LocalDateTime fechaCreacion;
}