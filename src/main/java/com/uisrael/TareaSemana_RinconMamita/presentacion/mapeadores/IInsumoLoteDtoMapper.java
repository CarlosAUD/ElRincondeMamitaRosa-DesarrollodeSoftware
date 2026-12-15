package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.InsumoLoteRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.InsumoLoteResponseDTO;

@Mapper(componentModel = "spring", uses = { ISucursalDtoMapper.class, IProveedorDtoMapper.class })
public interface IInsumoLoteDtoMapper {

    default InsumoLote toDomain(InsumoLoteRequestDTO dto) {
        if (dto == null) return null;
        Sucursal sucursal = new Sucursal(dto.getIdSucursal(), "SUC_REF", null, null, null, true);
        Proveedor proveedor = new Proveedor(dto.getIdProveedor(), "PROV_REF", "0000000000001", null, null);
        return new InsumoLote(null, sucursal, proveedor, dto.getNombreInsumo(), dto.getUnidadMedida(),
                dto.getFechaCaducidad(), dto.getStockActual(), dto.getStockMinimo());
    }

    InsumoLoteResponseDTO toResponseDto(InsumoLote domain);
}