package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;

public interface IPedidoRepositorio {
    Pedido guardar(Pedido pedido);
    Optional<Pedido> buscarPorId(Long id);
    List<Pedido> listarTodos();
    List<Pedido> listarPorEstado(String estado);
    List<Pedido> listarPorCliente(Long idCliente);
    void eliminar(Long id);
}