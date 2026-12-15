package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RecetaInsumoRequestDTO {
    @NotNull
    private Long idProductoMenu;
    @NotNull
    private Long idLoteInsumo;
    @NotNull
    private BigDecimal cantidadRequerida;
}