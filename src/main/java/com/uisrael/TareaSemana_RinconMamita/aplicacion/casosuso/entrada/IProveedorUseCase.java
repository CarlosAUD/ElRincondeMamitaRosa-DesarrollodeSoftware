package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;

public interface IProveedorUseCase {
    Proveedor crear(Proveedor proveedor);
    Proveedor obtenerPorId(Long id);
    List<Proveedor> listar();
    void eliminar(Long id);
}