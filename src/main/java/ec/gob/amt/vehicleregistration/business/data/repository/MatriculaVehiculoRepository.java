package ec.gob.amt.vehicleregistration.business.data.repository;

import ec.gob.amt.vehicleregistration.business.data.model.entities.MatriculaVehiculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaVehiculoRepository extends JpaRepository<MatriculaVehiculoEntity, Integer> {
    
    boolean existsByVehiculoPlacaAndAnio(String placa, Integer anio);
}