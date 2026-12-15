package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;

@Mapper(componentModel = "spring", uses = { ISucursalJpaMapper.class, IProveedorJpaMapper.class })
public interface IInsumoLoteJpaMapper {
    InsumoLote toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.InsumoLote entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.InsumoLote toEntity(InsumoLote domain);
}