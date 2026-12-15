package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.SucursalRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.SucursalResponseDTO;

@Mapper(componentModel = "spring")
public interface ISucursalDtoMapper {
    @Mapping(target = "idSucursal", ignore = true)
    Sucursal toDomain(SucursalRequestDTO dto);
    SucursalResponseDTO toResponseDto(Sucursal domain);
}