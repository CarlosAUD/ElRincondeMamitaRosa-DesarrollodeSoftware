package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;

public interface IRolRepositorio {
    Rol guardar(Rol rol);
    Optional<Rol> buscarPorId(Long id);
    List<Rol> listarTodos();
    void eliminar(Long id);
}