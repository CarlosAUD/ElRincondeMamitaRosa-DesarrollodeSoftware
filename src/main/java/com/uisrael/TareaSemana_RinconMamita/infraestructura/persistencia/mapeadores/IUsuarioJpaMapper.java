package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Usuario;

@Mapper(componentModel = "spring", uses = { IRolJpaMapper.class, ISucursalJpaMapper.class })
public interface IUsuarioJpaMapper {
    Usuario toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Usuario entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Usuario toEntity(Usuario domain);
}