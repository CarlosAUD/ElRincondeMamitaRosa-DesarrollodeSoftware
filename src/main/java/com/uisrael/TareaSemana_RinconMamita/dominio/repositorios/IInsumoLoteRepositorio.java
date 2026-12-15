package com.uisrael.TareaSemana_RinconMamita.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;

public interface IInsumoLoteRepositorio {
    InsumoLote guardar(InsumoLote insumo);
    Optional<InsumoLote> buscarPorId(Long id);
    List<InsumoLote> listarTodos();
    List<InsumoLote> listarInsumosConStockBajo();
    void eliminar(Long id);
}