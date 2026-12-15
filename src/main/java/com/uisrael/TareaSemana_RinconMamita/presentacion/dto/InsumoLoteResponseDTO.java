package com.uisrael.TareaSemana_RinconMamita.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

@Data
public class InsumoLoteResponseDTO {
    private Long idLoteInsumo;
    private SucursalResponseDTO sucursal;
    private ProveedorResponseDTO proveedor;
    private String nombreInsumo;
    private String unidadMedida;
    private LocalDate fechaCaducidad;
    private BigDecimal stockActual;
    private BigDecimal stockMinimo;
}