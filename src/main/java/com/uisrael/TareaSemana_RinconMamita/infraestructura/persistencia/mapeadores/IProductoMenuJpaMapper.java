package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;

@Mapper(componentModel = "spring", uses = { ICategoriaMenuJpaMapper.class })
public interface IProductoMenuJpaMapper {
    ProductoMenu toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.ProductoMenu entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.ProductoMenu toEntity(ProductoMenu domain);
}