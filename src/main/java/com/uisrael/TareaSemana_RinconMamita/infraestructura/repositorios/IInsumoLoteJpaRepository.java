package com.uisrael.TareaSemana_RinconMamita.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.InsumoLote;

public interface IInsumoLoteJpaRepository extends JpaRepository<InsumoLote, Long> {

    @Query("SELECT i FROM InsumoLote i WHERE i.stockActual <= i.stockMinimo")
    List<InsumoLote> listarInsumosConStockBajo();
}