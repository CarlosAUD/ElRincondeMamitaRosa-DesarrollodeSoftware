package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IRolUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IRolRepositorio;

public class RolUseCaseImpl implements IRolUseCase {

    private final IRolRepositorio repositorio;

    public RolUseCaseImpl(IRolRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Rol crear(Rol rol) {
        return repositorio.guardar(rol);
    }

    @Override
    public Rol obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con ID: " + id));
    }

    @Override
    public List<Rol> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}