package com.mx.mascotas.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.mascotas.entidad.Mascota;

@Repository
public interface MascotaDao extends JpaRepository<Mascota, Integer>{
	
	List<Mascota> findByIdResponsable(int idResponsable);
	
	List<Mascota> findByIdPropietario(int idPropietario);

}
