package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Proveedor;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IProveedorJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IProveedorJpaRepository;

public class ProveedorRepositorioImpl implements IProveedorRepositorio {

    private final IProveedorJpaRepository jpaRepository;
    private final IProveedorJpaMapper entityMapper;

    public ProveedorRepositorioImpl(IProveedorJpaRepository jpaRepository, IProveedorJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        var entity = entityMapper.toEntity(proveedor);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Proveedor> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<Proveedor> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}