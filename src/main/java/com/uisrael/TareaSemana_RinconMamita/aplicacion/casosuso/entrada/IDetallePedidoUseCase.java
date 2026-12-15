package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;

public interface IDetallePedidoUseCase {
    DetallePedido crear(DetallePedido detalle);
    DetallePedido obtenerPorId(Long id);
    List<DetallePedido> listar();
    void eliminar(Long id);
}