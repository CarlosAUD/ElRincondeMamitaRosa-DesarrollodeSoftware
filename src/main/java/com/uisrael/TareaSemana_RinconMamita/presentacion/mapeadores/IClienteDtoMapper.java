package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ClienteRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {
    @Mapping(target = "idCliente", ignore = true)
    Cliente toDomain(ClienteRequestDTO dto);
    ClienteResponseDTO toResponseDto(Cliente domain);
}