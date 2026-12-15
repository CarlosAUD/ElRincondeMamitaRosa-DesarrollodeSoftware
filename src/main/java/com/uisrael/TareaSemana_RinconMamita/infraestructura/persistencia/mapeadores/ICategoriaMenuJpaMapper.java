package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;

@Mapper(componentModel = "spring")
public interface ICategoriaMenuJpaMapper {
    CategoriaMenu toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.CategoriaMenu entity);

    @Mapping(target = "productos", ignore = true)
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.CategoriaMenu toEntity(CategoriaMenu domain);
}