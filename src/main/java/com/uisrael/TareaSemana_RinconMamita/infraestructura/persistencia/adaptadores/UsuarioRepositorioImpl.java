package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Usuario;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IUsuarioRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IUsuarioJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IUsuarioJpaRepository;

public class UsuarioRepositorioImpl implements IUsuarioRepositorio {

    private final IUsuarioJpaRepository jpaRepository;
    private final IUsuarioJpaMapper entityMapper;

    public UsuarioRepositorioImpl(IUsuarioJpaRepository jpaRepository, IUsuarioJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        var entity = entityMapper.toEntity(usuario);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<Usuario> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}