package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DetallePedidoRequestDTO {
    private Long idPedido;
    @NotNull
    private Long idProductoMenu;
    @Min(1)
    private int cantidad;
    @NotNull
    private BigDecimal precioUnitario;
    private String notasCocina;
}