package com.uisrael.TareaSemana_RinconMamita.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "insumos_lotes")
public class InsumoLote implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idLoteInsumo;
	private int idSucursal;
	private int idProveedor;
	private String nombreInsumo;
	private String unidadMedida;
	private LocalDate fechaCaducidad;
	private double stockActual;
	private double stockMinimo;

}