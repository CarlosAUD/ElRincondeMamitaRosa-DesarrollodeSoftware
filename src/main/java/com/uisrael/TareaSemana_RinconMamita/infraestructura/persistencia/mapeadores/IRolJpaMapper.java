package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;

@Mapper(componentModel = "spring")
public interface IRolJpaMapper {
    Rol toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Rol entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Rol toEntity(Rol domain);
}