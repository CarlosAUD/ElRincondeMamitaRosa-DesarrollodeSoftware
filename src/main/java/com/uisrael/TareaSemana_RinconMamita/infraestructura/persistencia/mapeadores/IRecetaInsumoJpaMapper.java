package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;

@Mapper(componentModel = "spring", uses = { IProductoMenuJpaMapper.class, IInsumoLoteJpaMapper.class })
public interface IRecetaInsumoJpaMapper {
    RecetaInsumo toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.RecetaInsumo entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.RecetaInsumo toEntity(RecetaInsumo domain);
}