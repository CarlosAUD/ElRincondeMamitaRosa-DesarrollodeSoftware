package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.InsumoLote;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IInsumoLoteRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IInsumoLoteJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IInsumoLoteJpaRepository;

public class InsumoLoteRepositorioImpl implements IInsumoLoteRepositorio {

    private final IInsumoLoteJpaRepository jpaRepository;
    private final IInsumoLoteJpaMapper entityMapper;

    public InsumoLoteRepositorioImpl(IInsumoLoteJpaRepository jpaRepository, IInsumoLoteJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public InsumoLote guardar(InsumoLote insumo) {
        var entity = entityMapper.toEntity(insumo);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<InsumoLote> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<InsumoLote> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<InsumoLote> listarInsumosConStockBajo() {
        return jpaRepository.listarInsumosConStockBajo().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}