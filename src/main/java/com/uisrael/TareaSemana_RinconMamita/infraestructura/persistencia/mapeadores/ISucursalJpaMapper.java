package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;

@Mapper(componentModel = "spring")
public interface ISucursalJpaMapper {
    Sucursal toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Sucursal entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Sucursal toEntity(Sucursal domain);
}