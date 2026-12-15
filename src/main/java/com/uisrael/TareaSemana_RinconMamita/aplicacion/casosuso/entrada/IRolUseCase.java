package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;

public interface IRolUseCase {
    Rol crear(Rol rol);
    Rol obtenerPorId(Long id);
    List<Rol> listar();
    void eliminar(Long id);
}