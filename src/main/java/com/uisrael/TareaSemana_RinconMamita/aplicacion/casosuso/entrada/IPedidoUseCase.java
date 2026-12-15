package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;

public interface IPedidoUseCase {
    Pedido crear(Pedido pedido);
    Pedido obtenerPorId(Long id);
    List<Pedido> listar();
    List<Pedido> listarPorEstado(String estado);
    List<Pedido> listarPorCliente(Long idCliente);
    void eliminar(Long id);
}