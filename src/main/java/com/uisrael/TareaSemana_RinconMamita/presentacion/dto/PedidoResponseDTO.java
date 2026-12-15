package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class PedidoResponseDTO {
    private Long idPedido;
    private ClienteResponseDTO cliente;
    private SucursalResponseDTO sucursal;
    private UsuarioResponseDTO cajero;
    private String canalPedido;
    private String estadoPedido;
    private LocalDateTime fechaPedido;
    private BigDecimal total;
    private List<DetallePedidoResponseDTO> detalles;
}