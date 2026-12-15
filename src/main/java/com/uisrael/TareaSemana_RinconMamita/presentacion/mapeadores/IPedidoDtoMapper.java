package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import java.util.Collections;
import java.util.List;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Usuario;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.PedidoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.PedidoResponseDTO;

@Mapper(componentModel = "spring", uses = {
    IClienteDtoMapper.class,
    ISucursalDtoMapper.class,
    IUsuarioDtoMapper.class,
    IDetallePedidoDtoMapper.class
})
public interface IPedidoDtoMapper {

    default Pedido toDomain(PedidoRequestDTO dto, IDetallePedidoDtoMapper detalleMapper) {
        if (dto == null) return null;
        Cliente cliente = new Cliente(dto.getIdCliente(), "0000000000", "CLI_REF", "NATURAL", "NUEVO", "0999999999", "DIR", "ZONA");
        Sucursal sucursal = new Sucursal(dto.getIdSucursal(), "SUC_REF", null, null, null, true);
        Usuario cajero = new Usuario(dto.getIdCajero(), null, null, "USR_REF", "usr@ref.com", "123", true, null);
        List<DetallePedido> detalles = (dto.getDetalles() == null)
                ? Collections.emptyList()
                : dto.getDetalles().stream().map(detalleMapper::toDomain).toList();
        return new Pedido(null, cliente, sucursal, cajero, dto.getCanalPedido(),
                dto.getEstadoPedido(), null, dto.getTotal(), detalles);
    }

    PedidoResponseDTO toResponseDto(Pedido domain);
}