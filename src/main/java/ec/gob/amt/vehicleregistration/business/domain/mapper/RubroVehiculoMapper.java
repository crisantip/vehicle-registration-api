package ec.gob.amt.vehicleregistration.business.domain.mapper;

import ec.gob.amt.vehicleregistration.business.data.model.entities.RubroVehiculoEntity;
import org.mapstruct.Mapper;

import ec.gob.amt.vehicleregistration.model.RubroVehiculo;

@Mapper(componentModel = "spring")
public interface RubroVehiculoMapper {
    
    RubroVehiculo toModel(RubroVehiculoEntity entity);
}