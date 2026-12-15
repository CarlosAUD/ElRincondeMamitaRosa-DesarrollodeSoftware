package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.CategoriaMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.ICategoriaMenuRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.ICategoriaMenuJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.ICategoriaMenuJpaRepository;

public class CategoriaMenuRepositorioImpl implements ICategoriaMenuRepositorio {

    private final ICategoriaMenuJpaRepository jpaRepository;
    private final ICategoriaMenuJpaMapper entityMapper;

    public CategoriaMenuRepositorioImpl(ICategoriaMenuJpaRepository jpaRepository, ICategoriaMenuJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public CategoriaMenu guardar(CategoriaMenu categoria) {
        var entity = entityMapper.toEntity(categoria);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<CategoriaMenu> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<CategoriaMenu> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}