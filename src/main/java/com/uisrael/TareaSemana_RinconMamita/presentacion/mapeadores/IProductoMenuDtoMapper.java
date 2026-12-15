package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProductoMenuRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProductoMenuResponseDTO;

@Mapper(componentModel = "spring", uses = { ICategoriaMenuDtoMapper.class })
public interface IProductoMenuDtoMapper {

    default ProductoMenu toDomain(ProductoMenuRequestDTO dto) {
        if (dto == null) return null;
        CategoriaMenu categoria = new CategoriaMenu(dto.getIdCategoria(), "CAT_REF", null);
        return new ProductoMenu(null, categoria, dto.getNombre(), dto.getDescripcion(),
                dto.getPrecioVenta(), dto.getTiempoPrepMin(), dto.isDisponible());
    }

    ProductoMenuResponseDTO toResponseDto(ProductoMenu domain);
}