package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {
    Cliente toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Cliente entity);

    @Mapping(target = "pedidos", ignore = true)
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Cliente toEntity(Cliente cliente);
}