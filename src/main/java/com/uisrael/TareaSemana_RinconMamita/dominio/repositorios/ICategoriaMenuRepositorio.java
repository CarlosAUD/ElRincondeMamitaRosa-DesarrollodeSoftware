package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;

public interface ICategoriaMenuRepositorio {
    CategoriaMenu guardar(CategoriaMenu categoria);
    Optional<CategoriaMenu> buscarPorId(Long id);
    List<CategoriaMenu> listarTodos();
    void eliminar(Long id);
}