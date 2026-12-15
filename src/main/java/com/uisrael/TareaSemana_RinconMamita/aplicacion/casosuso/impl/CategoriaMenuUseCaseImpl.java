package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.ICategoriaMenuUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.ICategoriaMenuRepositorio;

public class CategoriaMenuUseCaseImpl implements ICategoriaMenuUseCase {

    private final ICategoriaMenuRepositorio repositorio;

    public CategoriaMenuUseCaseImpl(ICategoriaMenuRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public CategoriaMenu crear(CategoriaMenu categoria) {
        return repositorio.guardar(categoria);
    }

    @Override
    public CategoriaMenu obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Categoría de menú no encontrada con ID: " + id));
    }

    @Override
    public List<CategoriaMenu> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}