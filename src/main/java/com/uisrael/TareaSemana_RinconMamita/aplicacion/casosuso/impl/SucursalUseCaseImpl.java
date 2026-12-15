package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.ISucursalUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.ISucursalRepositorio;

public class SucursalUseCaseImpl implements ISucursalUseCase {

    private final ISucursalRepositorio repositorio;

    public SucursalUseCaseImpl(ISucursalRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Sucursal crear(Sucursal sucursal) {
        return repositorio.guardar(sucursal);
    }

    @Override
    public Sucursal obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada con ID: " + id));
    }

    @Override
    public List<Sucursal> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}