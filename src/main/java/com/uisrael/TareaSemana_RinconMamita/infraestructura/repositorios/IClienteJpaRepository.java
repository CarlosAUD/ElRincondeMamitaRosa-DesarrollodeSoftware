package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Cliente;

public interface IClienteJpaRepository extends JpaRepository<Cliente, Long> {

    @Query("SELECT c FROM Cliente c WHERE c.identificacion = :identificacion")
    Optional<Cliente> buscarPorIdentificacion(@Param("identificacion") String identificacion);

    @Query("SELECT c FROM Cliente c WHERE c.segmentoFrecuencia = :segmento")
    List<Cliente> listarPorSegmento(@Param("segmento") String segmento);
}