package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.ProductoMenu;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IProductoMenuRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IProductoMenuJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IProductoMenuJpaRepository;

public class ProductoMenuRepositorioImpl implements IProductoMenuRepositorio {

    private final IProductoMenuJpaRepository jpaRepository;
    private final IProductoMenuJpaMapper entityMapper;

    public ProductoMenuRepositorioImpl(IProductoMenuJpaRepository jpaRepository, IProductoMenuJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public ProductoMenu guardar(ProductoMenu producto) {
        var entity = entityMapper.toEntity(producto);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<ProductoMenu> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<ProductoMenu> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<ProductoMenu> listarDisponiblesPorCategoria(Long idCategoria) {
        return jpaRepository.listarDisponiblesPorCategoria(idCategoria).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}