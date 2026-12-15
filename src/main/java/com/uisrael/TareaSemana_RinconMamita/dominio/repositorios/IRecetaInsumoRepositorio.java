package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;

public interface IRecetaInsumoRepositorio {
    RecetaInsumo guardar(RecetaInsumo receta);
    Optional<RecetaInsumo> buscarPorId(Long id);
    List<RecetaInsumo> listarTodos();
    void eliminar(Long id);
}