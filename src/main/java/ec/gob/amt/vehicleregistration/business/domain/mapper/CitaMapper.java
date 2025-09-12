package ec.gob.amt.vehicleregistration.business.domain.mapper;

import ec.gob.amt.vehicleregistration.business.data.model.entities.CitaEntity;
import ec.gob.amt.vehicleregistration.model.CitaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface CitaMapper {
    
    @Mapping(target = "cedula", source = "propietario.cedula")
    @Mapping(target = "placa", source = "vehiculo.placa")
    @Mapping(target = "fecha", expression = "java(entity.getFecha().format(java.time.format.DateTimeFormatter.ofPattern(\"dd/MM/yyyy\")))")
    @Mapping(target = "hora", expression = "java(entity.getHora().toString())")
    CitaResponse toResponse(CitaEntity entity);
}