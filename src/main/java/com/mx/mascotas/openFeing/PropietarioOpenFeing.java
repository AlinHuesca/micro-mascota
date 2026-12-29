package com.mx.mascotas.openFeing;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.mascotas.dto.PropietarioDto;

@FeignClient(name = "Propietarios", url = "http://localhost:9003", path = "/propietarios")
public interface PropietarioOpenFeing {
	
	@GetMapping("buscarPorId/{idPropietario}")
	public PropietarioDto buscarPorId(@PathVariable("idPropietario") int idPropietario);

}
