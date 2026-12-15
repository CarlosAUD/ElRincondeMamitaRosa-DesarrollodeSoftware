package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class RecetaInsumoResponseDTO {
    private Long idReceta;
    private ProductoMenuResponseDTO productoMenu;
    private InsumoLoteResponseDTO insumoLote;
    private BigDecimal cantidadRequerida;
}