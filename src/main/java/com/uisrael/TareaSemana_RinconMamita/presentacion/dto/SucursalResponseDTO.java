package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import lombok.Data;

@Data
public class SucursalResponseDTO {
    private Long idSucursal;
    private String nombre;
    private String zonaSector;
    private String direccion;
    private String telefono;
    private boolean activa;
}