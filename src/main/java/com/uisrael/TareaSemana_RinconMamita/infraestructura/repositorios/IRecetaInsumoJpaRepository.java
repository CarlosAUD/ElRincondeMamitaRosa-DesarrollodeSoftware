package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.RecetaInsumo;

public interface IRecetaInsumoJpaRepository extends JpaRepository<RecetaInsumo, Long> {
}