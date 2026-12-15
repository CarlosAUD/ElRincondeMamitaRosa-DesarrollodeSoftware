package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.RecetaInsumo;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IRecetaInsumoRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IRecetaInsumoJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IRecetaInsumoJpaRepository;

public class RecetaInsumoRepositorioImpl implements IRecetaInsumoRepositorio {

    private final IRecetaInsumoJpaRepository jpaRepository;
    private final IRecetaInsumoJpaMapper entityMapper;

    public RecetaInsumoRepositorioImpl(IRecetaInsumoJpaRepository jpaRepository, IRecetaInsumoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public RecetaInsumo guardar(RecetaInsumo receta) {
        var entity = entityMapper.toEntity(receta);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<RecetaInsumo> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<RecetaInsumo> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}