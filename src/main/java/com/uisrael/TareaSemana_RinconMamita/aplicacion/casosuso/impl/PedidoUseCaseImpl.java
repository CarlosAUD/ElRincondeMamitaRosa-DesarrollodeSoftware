package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IPedidoUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IPedidoRepositorio;

public class PedidoUseCaseImpl implements IPedidoUseCase {

    private final IPedidoRepositorio repositorio;

    public PedidoUseCaseImpl(IPedidoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Pedido crear(Pedido pedido) {
        return repositorio.guardar(pedido);
    }

    @Override
    public Pedido obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
    }

    @Override
    public List<Pedido> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public List<Pedido> listarPorEstado(String estado) {
        return repositorio.listarPorEstado(estado);
    }

    @Override
    public List<Pedido> listarPorCliente(Long idCliente) {
        return repositorio.listarPorCliente(idCliente);
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}