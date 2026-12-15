package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InsumoLoteRequestDTO {
    @NotNull
    private Long idSucursal;
    @NotNull
    private Long idProveedor;
    @NotBlank
    private String nombreInsumo;
    @NotBlank
    private String unidadMedida;
    @NotNull
    private LocalDate fechaCaducidad;
    @NotNull
    private BigDecimal stockActual;
    private BigDecimal stockMinimo;
}