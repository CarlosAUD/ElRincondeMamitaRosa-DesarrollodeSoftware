package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoMenuRequestDTO {
    @NotNull
    private Long idCategoria;
    @NotBlank
    private String nombre;
    private String descripcion;
    @NotNull
    private BigDecimal precioVenta;
    private int tiempoPrepMin = 15;
    private boolean disponible = true;
}