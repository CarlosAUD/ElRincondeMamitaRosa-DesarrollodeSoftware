package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import java.math.BigDecimal;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RecetaInsumoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RecetaInsumoResponseDTO;

@Mapper(componentModel = "spring", uses = { IProductoMenuDtoMapper.class, IInsumoLoteDtoMapper.class })
public interface IRecetaInsumoDtoMapper {

    default RecetaInsumo toDomain(RecetaInsumoRequestDTO dto) {
        if (dto == null) return null;
        ProductoMenu producto = new ProductoMenu(dto.getIdProductoMenu(), null, "PROD_REF", null, BigDecimal.ZERO, 0, true);
        InsumoLote lote = new InsumoLote(dto.getIdLoteInsumo(), null, null, "INS_REF", null, null, BigDecimal.ZERO, BigDecimal.ZERO);
        return new RecetaInsumo(null, producto, lote, dto.getCantidadRequerida());
    }

    RecetaInsumoResponseDTO toResponseDto(RecetaInsumo domain);
}