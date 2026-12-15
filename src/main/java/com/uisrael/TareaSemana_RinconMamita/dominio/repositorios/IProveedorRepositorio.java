package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;

public interface IProveedorRepositorio {
    Proveedor guardar(Proveedor proveedor);
    Optional<Proveedor> buscarPorId(Long id);
    List<Proveedor> listarTodos();
    void eliminar(Long id);
}