package ec.gob.amt.vehicleregistration.business.data.repository;

import ec.gob.amt.vehicleregistration.business.data.model.entities.CitaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<CitaEntity, Integer> {
}