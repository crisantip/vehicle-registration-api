package ec.gob.amt.vehicleregistration.business.data.repository;

import ec.gob.amt.vehicleregistration.business.data.model.entities.PropietarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropietarioRepository extends JpaRepository<PropietarioEntity, String> {
}