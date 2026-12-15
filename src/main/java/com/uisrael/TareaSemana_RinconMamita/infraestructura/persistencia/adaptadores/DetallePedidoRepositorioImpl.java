package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.DetallePedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IDetallePedidoRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IDetallePedidoJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IDetallePedidoJpaRepository;

public class DetallePedidoRepositorioImpl implements IDetallePedidoRepositorio {

    private final IDetallePedidoJpaRepository jpaRepository;
    private final IDetallePedidoJpaMapper entityMapper;

    public DetallePedidoRepositorioImpl(IDetallePedidoJpaRepository jpaRepository, IDetallePedidoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public DetallePedido guardar(DetallePedido detalle) {
        var entity = entityMapper.toEntity(detalle);
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<DetallePedido> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<DetallePedido> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}