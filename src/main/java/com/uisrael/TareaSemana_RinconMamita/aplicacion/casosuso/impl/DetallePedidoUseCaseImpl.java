package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IDetallePedidoUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IDetallePedidoRepositorio;

public class DetallePedidoUseCaseImpl implements IDetallePedidoUseCase {

    private final IDetallePedidoRepositorio repositorio;

    public DetallePedidoUseCaseImpl(IDetallePedidoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public DetallePedido crear(DetallePedido detalle) {
        return repositorio.guardar(detalle);
    }

    @Override
    public DetallePedido obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado con ID: " + id));
    }

    @Override
    public List<DetallePedido> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}