package ec.gob.amt.vehicleregistration.business.domain.mapper;

import ec.gob.amt.vehicleregistration.business.data.model.entities.MatriculaVehiculoEntity;
import ec.gob.amt.vehicleregistration.model.MatriculaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MatriculaMapper {
    
    @Mapping(target = "placa", source = "vehiculo.placa")
    MatriculaResponse toResponse(MatriculaVehiculoEntity entity);
}