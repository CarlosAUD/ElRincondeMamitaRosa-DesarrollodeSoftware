package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Usuario;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IUsuarioRepositorio;

public class UsuarioUseCaseImpl implements IUsuarioUseCase {

    private final IUsuarioRepositorio repositorio;

    public UsuarioUseCaseImpl(IUsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Usuario crear(Usuario usuario) {
        return repositorio.guardar(usuario);
    }

    @Override
    public Usuario obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    @Override
    public List<Usuario> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}