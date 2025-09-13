package ec.gob.amt.vehicleregistration.business.domain.mapper;

import ec.gob.amt.vehicleregistration.business.data.model.entities.MatriculaVehiculoEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.ObservacionMatriculaEntity;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponse;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponseObservacionesInner;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponsePropietario;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponseVehiculo;
import ec.gob.amt.vehicleregistration.model.RubroVehiculo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class MatriculaDetalleMapper {
    
    @Autowired
    private MatriculaMapper matriculaMapper;
    
    public MatriculaDetalleResponse toDetalleResponse(MatriculaVehiculoEntity entity, List<RubroVehiculo> rubros, List<ObservacionMatriculaEntity> observaciones) {
        MatriculaDetalleResponse response = new MatriculaDetalleResponse();
        
        // Matrícula
        response.matricula(matriculaMapper.toResponse(entity));
        
        // Propietario
        MatriculaDetalleResponsePropietario propietario = new MatriculaDetalleResponsePropietario();
        propietario.cedula(entity.getVehiculo().getPropietario().getCedula());
        propietario.nombres(entity.getVehiculo().getPropietario().getNombres());
        propietario.apellidos(entity.getVehiculo().getPropietario().getApellidos());
        response.propietario(propietario);
        
        // Vehículo
        MatriculaDetalleResponseVehiculo vehiculo = new MatriculaDetalleResponseVehiculo();
        vehiculo.placa(entity.getVehiculo().getPlaca());
        vehiculo.marca(entity.getVehiculo().getMarca());
        vehiculo.modelo(entity.getVehiculo().getModelo());
        vehiculo.anio(entity.getVehiculo().getAnio());
        response.vehiculo(vehiculo);
        
        // Rubros
        response.rubros(rubros);
        
        // Observaciones
        var observacionesResponse = observaciones.stream()
            .map(obs -> {
                var obsResp = new MatriculaDetalleResponseObservacionesInner();
                obsResp.observacion(obs.getObservacion());
                obsResp.fechaCreacion(obs.getFechaCreacion().atOffset(ZoneOffset.UTC));
                return obsResp;
            })
            .toList();
        response.observaciones(observacionesResponse);
        
        return response;
    }
}