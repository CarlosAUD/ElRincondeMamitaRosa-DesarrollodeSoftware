package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Sucursal;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.ISucursalRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.ISucursalJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.ISucursalJpaRepository;

public class SucursalRepositorioImpl implements ISucursalRepositorio {

    private final ISucursalJpaRepository jpaRepository;
    private final ISucursalJpaMapper entityMapper;

    public SucursalRepositorioImpl(ISucursalJpaRepository jpaRepository, ISucursalJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Sucursal guardar(Sucursal sucursal) {
        var entity = entityMapper.toEntity(sucursal);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Sucursal> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<Sucursal> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}