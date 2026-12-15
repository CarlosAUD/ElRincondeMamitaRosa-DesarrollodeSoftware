package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Usuario;

public interface IUsuarioJpaRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u WHERE u.correo = :correo AND u.estado = true")
    Optional<Usuario> buscarActivoPorCorreo(@Param("correo") String correo);
}