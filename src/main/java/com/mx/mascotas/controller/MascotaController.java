package com.mx.mascotas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.mascotas.dto.Respuesta;
import com.mx.mascotas.entidad.Mascota;
import com.mx.mascotas.service.MascotaService;

@RestController
@RequestMapping("mascotas")
//@CrossOrigin
public class MascotaController {

	final MascotaService mascotaService;
	
	MascotaController(MascotaService mascotaService){
		this.mascotaService=mascotaService;
	}
	
	@GetMapping("listar")
	public ResponseEntity<?>listar(){
		return mascotaService.listar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Mascota mascota) {
		return mascotaService.guardar(mascota);
	}
	
	@PostMapping("editar")
	public Respuesta editar(@RequestBody Mascota mascota) {
		return mascotaService.editar(mascota);
	}
	
	@GetMapping("eliminar/{idMascota}")
	public Respuesta eliminar(@PathVariable("idMascota")int idMascota) {
		return mascotaService.eliminar(idMascota);
	}
	
	@GetMapping("buscarId/{idMascota}")
	public ResponseEntity<?>buscarId(@PathVariable("idMascota") int idMascota){
		return mascotaService.buscar(idMascota);
	}
	
	@GetMapping("buscarPorResponsable/{idResponsable}")
	public ResponseEntity<?>buscarResponsable(@PathVariable("idResponsable")int idResponsable){
		return mascotaService.buscarResponsable(idResponsable);
	}
	
	@GetMapping("buscarPorPropietario/{idPropietario}")
	public ResponseEntity<?>buscarPropietario(@PathVariable("idPropietario") int idPropietario){
		return mascotaService.buscarPropietario(idPropietario);
	}
}
