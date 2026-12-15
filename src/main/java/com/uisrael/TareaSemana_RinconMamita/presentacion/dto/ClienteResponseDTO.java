package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import lombok.Data;

@Data
public class ClienteResponseDTO {
    private Long idCliente;
    private String identificacion;
    private String nombreRazon;
    private String tipoCliente;
    private String segmentoFrecuencia;
    private String telefono;
    private String direccion;
    private String referenciaZona;
}