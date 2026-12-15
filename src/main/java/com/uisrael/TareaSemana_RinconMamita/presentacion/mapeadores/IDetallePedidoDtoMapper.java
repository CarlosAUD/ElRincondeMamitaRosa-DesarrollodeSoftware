package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import java.math.BigDecimal;
import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.DetallePedidoRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.DetallePedidoResponseDTO;

@Mapper(componentModel = "spring", uses = { IProductoMenuDtoMapper.class })
public interface IDetallePedidoDtoMapper {

    default DetallePedido toDomain(DetallePedidoRequestDTO dto) {
        if (dto == null) return null;
        Pedido pedido = (dto.getIdPedido() != null)
                ? new Pedido(dto.getIdPedido(), null, null, null, null, null, null, null, null)
                : null;
        ProductoMenu producto = new ProductoMenu(dto.getIdProductoMenu(), null, "PROD_REF", null, BigDecimal.ZERO, 0, true);
        return new DetallePedido(null, pedido, producto, dto.getCantidad(), dto.getPrecioUnitario(), dto.getNotasCocina());
    }

    DetallePedidoResponseDTO toResponseDto(DetallePedido domain);
}