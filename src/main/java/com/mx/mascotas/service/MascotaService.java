package com.mx.mascotas.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.mascotas.dao.MascotaDao;
import com.mx.mascotas.dto.PropietarioDto;
import com.mx.mascotas.dto.ResponsableDto;
import com.mx.mascotas.dto.Respuesta;
import com.mx.mascotas.entidad.Mascota;
import com.mx.mascotas.openFeing.PropietarioOpenFeing;
import com.mx.mascotas.openFeing.ResponsableOpenFeing;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class MascotaService {
	
	final MascotaDao mascotaDao;
	final ResponsableOpenFeing responsableFeing;
	final PropietarioOpenFeing propietarioFeing;
	
	MascotaService(MascotaDao mascotaDao, ResponsableOpenFeing responsableFeing, PropietarioOpenFeing propietarioFeing ){
		this.mascotaDao=mascotaDao;
		this.propietarioFeing=propietarioFeing;
		this.responsableFeing=responsableFeing;
	}
	
	public ResponseEntity<?>listar(){
		List<Mascota> mascotas = mascotaDao.findAll();
		if(mascotas.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.status(200).body(mascotas);
	}
	
	@CircuitBreaker(name = "buscar", fallbackMethod="fallbackBusqueda")
	public Respuesta guardar(Mascota mascota) {
		if(mascotaDao.existsById(mascota.getIdMascota())) {
			return new Respuesta("No se guardo mascota por que el Id ya existe", false, mascota.getIdMascota());
		}
		
		ResponsableDto responsable = responsableFeing.buscarId(mascota.getIdResponsable());
		if(responsable == null) {
			return new Respuesta("El responsable que intentas darle a la mascota no existe", false, mascota.getIdResponsable());
		}
		 
		PropietarioDto propietario = propietarioFeing.buscarPorId(mascota.getIdPropietario());
		if(propietario == null) {
			return new Respuesta("El propietario que intentas darle a la mascota no existe", false, mascota.getIdPropietario());
		}
		
		mascotaDao.save(mascota);
		return new Respuesta("Se guardo mascota correctamente", true, mascota);
	}
	
	
	@CircuitBreaker(name = "buscar", fallbackMethod="fallbackBusqueda")
	public Respuesta editar(Mascota mascota) {
		if(mascotaDao.findById(mascota.getIdMascota()).isEmpty()) {
			return new Respuesta ("No se edito porque el id no existe", false, mascota.getIdMascota());
		}
		
		ResponsableDto responsable = responsableFeing.buscarId(mascota.getIdResponsable());
		if(responsable == null) {
			return new Respuesta("El responsable que intentas darle a la mascota no existe", false, mascota.getIdResponsable());
		}
		
		PropietarioDto propietario = propietarioFeing.buscarPorId(mascota.getIdPropietario());
		if(propietario == null) {
			return new Respuesta("El propietario que intentas darle a la mascota no existe", false, mascota.getIdPropietario());
		}
		
		mascotaDao.save(mascota);
		return new Respuesta("Se modifico mascota correctamente", true, mascota);
	}
	
	
	public Respuesta eliminar(int idMascota) {
		Mascota mascota = mascotaDao.findById(idMascota).orElse(null);
		if(mascota == null) {
			return new Respuesta("La mascota que intentas eliminar no existe", false, idMascota);
		}
		mascotaDao.delete(mascota);
		return new Respuesta("Se elimino correctamente mascota", true, mascota);	
	}
	
	
	public ResponseEntity<?> buscar(int idMascota){
		Mascota mascota = mascotaDao.findById(idMascota).orElse(null);
		if(mascota == null) {
			return ResponseEntity.status(204).build();
		}
		return ResponseEntity.status(200).body(mascota);
	}
	
	public ResponseEntity<?> buscarPropietario(int idPropietario){
		List<Mascota> propietario = mascotaDao.findByIdPropietario(idPropietario);
		if(propietario != null) {
			return ResponseEntity.status(200).body(propietario);	
		}
		
		return ResponseEntity.status(404).build();
	}
	
	public ResponseEntity<?> buscarResponsable(int idResponsable){
		List<Mascota> responsable = mascotaDao.findByIdResponsable(idResponsable);
		if(responsable != null) {
			return ResponseEntity.status(200).body(responsable);
		}
		
		return ResponseEntity.status(404).build();
	}
	
	//
	public Respuesta fallbackBusqueda(Mascota mascota, Throwable t) {
		return new Respuesta("Una disculpa el servicio no esta disponible", false, t.getMessage());
	}
	

}
