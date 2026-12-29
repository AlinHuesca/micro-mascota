package com.mx.mascotas.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MASCOTA")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Mascota {
	
	@Id
	@Column(name ="ID_MASCOTA")
	private int idMascota;
	
	@Column(name = "NOMBRE")
	private String nombreMascota;
	
	@Column(name = "RAZA")
	private String raza;
	
	@Column(name = "EDAD")
	private int edad;
	
	@Column(name = "RAZON_VISITA")
	private String razonVisita;
	
	@Column(name = "ID_RESPONSABLE")
	private int idResponsable;
	
	@Column(name = "ID_PROPIETARIO")
	private int idPropietario;

}
