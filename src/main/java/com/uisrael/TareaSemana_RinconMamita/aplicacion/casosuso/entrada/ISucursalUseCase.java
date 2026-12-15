package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;

public interface ISucursalUseCase {
    Sucursal crear(Sucursal sucursal);
    Sucursal obtenerPorId(Long id);
    List<Sucursal> listar();
    void eliminar(Long id);
}