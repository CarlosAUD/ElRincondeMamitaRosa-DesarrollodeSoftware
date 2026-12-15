package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;

public interface IClienteUseCase {
    Cliente crear(Cliente cliente);
    Cliente obtenerPorId(Long id);
    Cliente obtenerPorIdentificacion(String identificacion);
    List<Cliente> listar();
    void eliminar(Long id);
}