package com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.impl;

import java.util.List;
import com.uisrael.TareaSemana_RinconMamita.aplicacion.casosuso.entrada.IInsumoLoteUseCase;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IInsumoLoteRepositorio;

public class InsumoLoteUseCaseImpl implements IInsumoLoteUseCase {

    private final IInsumoLoteRepositorio repositorio;

    public InsumoLoteUseCaseImpl(IInsumoLoteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public InsumoLote crear(InsumoLote insumo) {
        return repositorio.guardar(insumo);
    }

    @Override
    public InsumoLote obtenerPorId(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Lote de insumo no encontrado con ID: " + id));
    }

    @Override
    public List<InsumoLote> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public List<InsumoLote> listarInsumosConStockBajo() {
        return repositorio.listarInsumosConStockBajo();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.eliminar(id);
    }
}