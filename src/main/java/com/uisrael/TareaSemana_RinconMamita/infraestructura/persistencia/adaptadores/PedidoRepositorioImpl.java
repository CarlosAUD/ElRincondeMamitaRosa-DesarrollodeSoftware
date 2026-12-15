package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana_RinconMamita.dominio.entidades.Pedido;
import com.uisrael.TareaSemana_RinconMamita.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.mapeadores.IPedidoJpaMapper;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios.IPedidoJpaRepository;

public class PedidoRepositorioImpl implements IPedidoRepositorio {

    private final IPedidoJpaRepository jpaRepository;
    private final IPedidoJpaMapper entityMapper;

    public PedidoRepositorioImpl(IPedidoJpaRepository jpaRepository, IPedidoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        var entity = entityMapper.toEntity(pedido);
        if (entity.getDetalles() != null) {
            entity.getDetalles().forEach(det -> det.setPedido(entity));
        }
        return entityMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<Pedido> listarTodos() {
        return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<Pedido> listarPorEstado(String estado) {
        return jpaRepository.listarPorEstado(estado).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public List<Pedido> listarPorCliente(Long idCliente) {
        return jpaRepository.listarPorCliente(idCliente).stream().map(entityMapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }
}