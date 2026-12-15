package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IRecetaInsumoUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IRecetaInsumoRepositorio;

public class RecetaInsumoUseCaseImpl implements IRecetaInsumoUseCase {

    private final IRecetaInsumoRepositorio repositorio;

    public RecetaInsumoUseCaseImpl(IRecetaInsumoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public RecetaInsumo crear(RecetaInsumo receta) {
        return repositorio.guardar(receta);
    }

    @Override
    public RecetaInsumo obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada con ID: " + id));
    }

    @Override
    public List<RecetaInsumo> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}