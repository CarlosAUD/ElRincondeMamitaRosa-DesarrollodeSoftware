package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.ProductoMenu;

public interface IProductoMenuJpaRepository extends JpaRepository<ProductoMenu, Long> {

    @Query("SELECT pm FROM ProductoMenu pm WHERE pm.disponible = true AND pm.categoria.idCategoria = :idCategoria")
    List<ProductoMenu> listarDisponiblesPorCategoria(@Param("idCategoria") Long idCategoria);
}