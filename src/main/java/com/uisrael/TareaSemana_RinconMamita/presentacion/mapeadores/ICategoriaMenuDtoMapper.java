package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.CategoriaMenuRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.CategoriaMenuResponseDTO;

@Mapper(componentModel = "spring")
public interface ICategoriaMenuDtoMapper {
    @Mapping(target = "idCategoria", ignore = true)
    CategoriaMenu toDomain(CategoriaMenuRequestDTO dto);
    CategoriaMenuResponseDTO toResponseDto(CategoriaMenu domain);
}