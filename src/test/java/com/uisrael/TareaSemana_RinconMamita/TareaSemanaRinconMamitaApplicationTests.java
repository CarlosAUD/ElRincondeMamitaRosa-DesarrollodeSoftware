package com.uisrael.TareaSemana_RinconMamita;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa.Cliente;

@SpringBootTest
class TareaSemanaRinconMamitaApplicationTests {

	@Test
	void contextLoads() {
		Cliente nuevo = new Cliente();
		nuevo.setNombreRazon("Carlos");
		System.out.println("Cliente de prueba: " + nuevo.getNombreRazon());
	}

}