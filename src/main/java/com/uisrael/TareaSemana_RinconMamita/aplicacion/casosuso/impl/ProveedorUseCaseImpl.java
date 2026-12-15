package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IProveedorUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IProveedorRepositorio;

public class ProveedorUseCaseImpl implements IProveedorUseCase {

    private final IProveedorRepositorio repositorio;

    public ProveedorUseCaseImpl(IProveedorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Proveedor crear(Proveedor proveedor) {
        return repositorio.guardar(proveedor);
    }

    @Override
    public Proveedor obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con ID: " + id));
    }

    @Override
    public List<Proveedor> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}