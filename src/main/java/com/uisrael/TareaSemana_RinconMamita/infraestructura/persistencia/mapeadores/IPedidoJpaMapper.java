package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;

@Mapper(componentModel = "spring", uses = {
    IClienteJpaMapper.class,
    ISucursalJpaMapper.class,
    IUsuarioJpaMapper.class,
    IDetallePedidoJpaMapper.class
})
public interface IPedidoJpaMapper {
    Pedido toDomain(com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Pedido entity);
    com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Pedido toEntity(Pedido domain);
}