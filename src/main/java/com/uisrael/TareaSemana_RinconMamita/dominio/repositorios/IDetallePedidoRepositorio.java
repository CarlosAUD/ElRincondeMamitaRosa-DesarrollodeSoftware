package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;

public interface IDetallePedidoRepositorio {
    DetallePedido guardar(DetallePedido detalle);
    Optional<DetallePedido> buscarPorId(Long id);
    List<DetallePedido> listarTodos();
    void eliminar(Long id);
}