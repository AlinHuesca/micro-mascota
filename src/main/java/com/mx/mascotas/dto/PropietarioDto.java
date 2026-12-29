package com.mx.mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PropietarioDto {
	
	private int idPropietario;
	private String nombrePropietario;
	private String direccion;
	private String contacto;
	
}
