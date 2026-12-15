package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Rol;

public interface IRolJpaRepository extends JpaRepository<Rol, Long> {
}