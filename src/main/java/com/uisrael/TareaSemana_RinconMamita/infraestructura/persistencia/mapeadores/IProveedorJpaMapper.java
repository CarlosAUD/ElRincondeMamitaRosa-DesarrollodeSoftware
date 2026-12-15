package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;

@Mapper(componentModel = "spring")
public interface IProveedorJpaMapper {
    Proveedor toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Proveedor entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Proveedor toEntity(Proveedor domain);
}