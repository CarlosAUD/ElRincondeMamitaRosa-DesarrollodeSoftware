package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IClienteUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IClienteRepositorio;

public class ClienteUseCaseImpl implements IClienteUseCase {

    private final IClienteRepositorio repositorio;

    public ClienteUseCaseImpl(IClienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Cliente crear(Cliente cliente) {
        return repositorio.guardar(cliente);
    }

    @Override
    public Cliente obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    @Override
    public Cliente obtenerPorIdentificacion(String identificacion) {
        return repositorio.buscarPorIdentificacion(identificacion)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con identificación: " + identificacion));
    }

    @Override
    public List<Cliente> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}