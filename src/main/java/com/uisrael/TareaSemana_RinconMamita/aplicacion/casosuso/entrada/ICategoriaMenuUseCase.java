package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;

public interface ICategoriaMenuUseCase {
    CategoriaMenu crear(CategoriaMenu categoria);
    CategoriaMenu obtenerPorId(Long id);
    List<CategoriaMenu> listar();
    void eliminar(Long id);
}