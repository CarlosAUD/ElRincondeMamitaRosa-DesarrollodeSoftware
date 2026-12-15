package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PedidoRequestDTO {
    @NotNull
    private Long idCliente;
    @NotNull
    private Long idSucursal;
    @NotNull
    private Long idCajero;
    @NotBlank
    private String canalPedido;
    private String estadoPedido;
    private BigDecimal total;
    private List<DetallePedidoRequestDTO> detalles;
}