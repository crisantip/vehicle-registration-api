package ec.gob.amt.vehicleregistration.business.data.repository;

import ec.gob.amt.vehicleregistration.business.data.model.entities.ObservacionMatriculaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ObservacionMatriculaRepository extends JpaRepository<ObservacionMatriculaEntity, Integer> {
    
    List<ObservacionMatriculaEntity> findByMatriculaIdMatriculaOrderByFechaCreacionDesc(Integer idMatricula);
}