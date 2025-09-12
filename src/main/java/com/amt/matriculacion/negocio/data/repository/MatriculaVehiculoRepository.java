package com.amt.matriculacion.negocio.data.repository;

import com.amt.matriculacion.negocio.data.model.entities.MatriculaVehiculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaVehiculoRepository extends JpaRepository<MatriculaVehiculoEntity, Integer> {
}