package com.uisrael.TareaSemana_RinconMamita.presentacion.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Usuario;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.TareaSemana_RinconMamita.presentacion.dto.UsuarioResponseDTO;

@Mapper(componentModel = "spring", uses = { IRolDtoMapper.class, ISucursalDtoMapper.class })
public interface IUsuarioDtoMapper {

    default Usuario toDomain(UsuarioRequestDTO dto) {
        if (dto == null) return null;
        Rol rol = new Rol(dto.getIdRol(), "ROL_REF", null);
        Sucursal sucursal = (dto.getIdSucursal() != null)
                ? new Sucursal(dto.getIdSucursal(), "SUC_REF", null, null, null, true)
                : null;
        return new Usuario(null, rol, sucursal, dto.getNombreCompleto(), dto.getCorreo(),
                dto.getPasswordHash(), dto.isEstado(), null);
    }

    UsuarioResponseDTO toResponseDto(Usuario domain);
}