package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;

public interface IRecetaInsumoUseCase {
    RecetaInsumo crear(RecetaInsumo receta);
    RecetaInsumo obtenerPorId(Long id);
    List<RecetaInsumo> listar();
    void eliminar(Long id);
}