package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Pedido;

public interface IPedidoJpaRepository extends JpaRepository<Pedido, Long> {

    @Query("SELECT p FROM Pedido p WHERE p.estadoPedido = :estado ORDER BY p.fechaPedido DESC")
    List<Pedido> listarPorEstado(@Param("estado") String estado);

    @Query("SELECT p FROM Pedido p WHERE p.cliente.idCliente = ?1")
    List<Pedido> listarPorCliente(Long idCliente);
}