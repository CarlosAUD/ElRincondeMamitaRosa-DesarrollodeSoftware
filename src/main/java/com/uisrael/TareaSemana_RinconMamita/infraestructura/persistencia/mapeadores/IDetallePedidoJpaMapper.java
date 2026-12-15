package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;

@Mapper(componentModel = "spring", uses = { IProductoMenuJpaMapper.class })
public interface IDetallePedidoJpaMapper {
    @Mapping(target = "pedido", ignore = true)
    DetallePedido toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.DetallePedido entity);

    @Mapping(target = "pedido", ignore = true)
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.DetallePedido toEntity(DetallePedido domain);
}