package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Rol;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IRolRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IRolJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IRolJpaRepository;

public class RolRepositorioImpl implements IRolRepositorio {

    private final IRolJpaRepository jpaRepository;
    private final IRolJpaMapper entityMapper;

    public RolRepositorioImpl(IRolJpaRepository jpaRepository, IRolJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Rol guardar(Rol rol) {
        var entity = entityMapper.toEntity(rol);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Rol> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<Rol> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}