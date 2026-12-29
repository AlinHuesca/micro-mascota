package com.mx.mascotas.openFeing;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.mascotas.dto.ResponsableDto;

@FeignClient(name = "Responsables", url = "http://localhost:9002", path = "/responsables")
public interface ResponsableOpenFeing {
	
	@GetMapping("buscarId/{idResponsable}")
	public ResponsableDto buscarId(@PathVariable("idResponsable")int idResponsable);
}
