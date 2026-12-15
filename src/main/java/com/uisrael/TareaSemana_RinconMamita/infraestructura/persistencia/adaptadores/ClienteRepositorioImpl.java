package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Cliente;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IClienteRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IClienteJpaRepository;

public class ClienteRepositorioImpl implements IClienteRepositorio {

    private final IClienteJpaRepository jpaRepository;
    private final IClienteJpaMapper entityMapper;

    public ClienteRepositorioImpl(IClienteJpaRepository jpaRepository, IClienteJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        var entity = entityMapper.toEntity(cliente);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public Optional<Cliente> buscarPorIdentificacion(String identificacion) {
        return jpaRepository.buscarPorIdentificacion(identificacion).map(entityMapper::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}