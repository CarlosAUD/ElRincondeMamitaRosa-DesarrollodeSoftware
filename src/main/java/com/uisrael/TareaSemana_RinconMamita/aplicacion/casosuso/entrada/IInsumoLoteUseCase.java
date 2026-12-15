package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;

public interface IInsumoLoteUseCase {
    InsumoLote crear(InsumoLote insumo);
    InsumoLote obtenerPorId(Long id);
    List<InsumoLote> listar();
    List<InsumoLote> listarInsumosConStockBajo();
    void eliminar(Long id);
}