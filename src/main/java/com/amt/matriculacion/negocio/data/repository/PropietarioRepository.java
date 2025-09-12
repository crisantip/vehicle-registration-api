package com.amt.matriculacion.negocio.data.repository;

import com.amt.matriculacion.negocio.data.model.entities.PropietarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropietarioRepository extends JpaRepository<PropietarioEntity, String> {
}