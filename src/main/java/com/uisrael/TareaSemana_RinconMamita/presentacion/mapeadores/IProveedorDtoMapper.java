package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProveedorRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ProveedorResponseDTO;

@Mapper(componentModel = "spring")
public interface IProveedorDtoMapper {
    @Mapping(target = "idProveedor", ignore = true)
    Proveedor toDomain(ProveedorRequestDTO dto);
    ProveedorResponseDTO toResponseDto(Proveedor domain);
}