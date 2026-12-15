package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;

public interface ISucursalRepositorio {
    Sucursal guardar(Sucursal sucursal);
    Optional<Sucursal> buscarPorId(Long id);
    List<Sucursal> listarTodos();
    void eliminar(Long id);
}