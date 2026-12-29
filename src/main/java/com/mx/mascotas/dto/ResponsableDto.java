package com.mx.mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponsableDto {
	
	private int idResponsable;
	private String nombreResponsable;
	private String contacto;	
	private int idVeterinaria;

}
