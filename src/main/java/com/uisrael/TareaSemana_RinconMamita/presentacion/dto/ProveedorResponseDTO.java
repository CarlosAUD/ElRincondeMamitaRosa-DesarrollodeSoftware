package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import lombok.Data;

@Data
public class ProveedorResponseDTO {
    private Long idProveedor;
    private String razonSocial;
    private String ruc;
    private String telefono;
    private String correoContacto;
}