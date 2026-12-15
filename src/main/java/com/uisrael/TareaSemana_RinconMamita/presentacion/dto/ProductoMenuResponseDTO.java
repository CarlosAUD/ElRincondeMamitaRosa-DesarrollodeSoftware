package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductoMenuResponseDTO {
    private Long idProductoMenu;
    private CategoriaMenuResponseDTO categoria;
    private String nombre;
    private String descripcion;
    private BigDecimal precioVenta;
    private int tiempoPrepMin;
    private boolean disponible;
}