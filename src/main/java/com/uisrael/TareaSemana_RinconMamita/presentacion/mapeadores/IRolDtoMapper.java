package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RolRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.RolResponseDTO;

@Mapper(componentModel = "spring")
public interface IRolDtoMapper {
    @Mapping(target = "idRol", ignore = true)
    Rol toDomain(RolRequestDTO dto);
    RolResponseDTO toResponseDto(Rol domain);
}