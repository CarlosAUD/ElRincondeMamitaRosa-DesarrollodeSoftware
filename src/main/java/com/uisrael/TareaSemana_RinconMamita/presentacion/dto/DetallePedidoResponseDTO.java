package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DetallePedidoResponseDTO {
    private Long idDetalle;
    private ProductoMenuResponseDTO productoMenu;
    private int cantidad;
    private BigDecimal precioUnitario;
    private String notasCocina;
}