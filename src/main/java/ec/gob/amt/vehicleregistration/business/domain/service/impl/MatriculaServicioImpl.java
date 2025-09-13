package ec.gob.amt.vehicleregistration.business.domain.service.impl;

import ec.gob.amt.vehicleregistration.business.data.model.entities.MatriculaVehiculoEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.ObservacionMatriculaEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.VehiculoEntity;
import ec.gob.amt.vehicleregistration.business.data.repository.MatriculaVehiculoRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.ObservacionMatriculaRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.VehiculoRepository;
import ec.gob.amt.vehicleregistration.business.domain.exception.BusinessException;
import ec.gob.amt.vehicleregistration.business.domain.exception.ValidationException;
import ec.gob.amt.vehicleregistration.business.domain.mapper.MatriculaDetalleMapper;
import ec.gob.amt.vehicleregistration.business.domain.mapper.MatriculaMapper;
import ec.gob.amt.vehicleregistration.business.domain.service.MatriculaServicio;
import ec.gob.amt.vehicleregistration.business.domain.service.RubroServicio;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponse;
import ec.gob.amt.vehicleregistration.model.MatriculaEstadoRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class MatriculaServicioImpl implements MatriculaServicio {

    private final MatriculaVehiculoRepository matriculaRepository;
    private final ObservacionMatriculaRepository observacionRepository;
    private final VehiculoRepository vehiculoRepository;
    private final MatriculaMapper matriculaMapper;
    private final MatriculaDetalleMapper matriculaDetalleMapper;
    private final RubroServicio rubroServicio;

    @Override
    @Transactional
    public MatriculaResponse createMatricula(MatriculaRequest request) {

        rubroServicio.validarRubrosPendientes(request.getPlaca());

        VehiculoEntity vehiculo = vehiculoRepository.findById(request.getPlaca())
            .orElseThrow(() -> new ValidationException("placa", request.getPlaca(), "Vehículo no encontrado"));

        int anioActual = LocalDate.now().getYear();

        boolean existeMatricula = matriculaRepository.existsByVehiculoPlacaAndAnio(request.getPlaca(), anioActual);
        if (existeMatricula) {
            throw new BusinessException(String.format("Ya existe una matrícula para el vehículo %s en el año %d", request.getPlaca(), anioActual));
        }

        MatriculaVehiculoEntity entity = new MatriculaVehiculoEntity();
        entity.setVehiculo(vehiculo);
        entity.setAnio(anioActual);
        entity.setEstado(MatriculaVehiculoEntity.EstadoMatricula.REVISION_DOCUMENTOS);
        
        MatriculaVehiculoEntity savedEntity = matriculaRepository.save(entity);
        return matriculaMapper.toResponse(savedEntity);
    }
    
    @Override
    @Transactional
    public MatriculaResponse updateMatriculaEstado(String placa, MatriculaEstadoRequest request) {
        int anioActual = LocalDate.now().getYear();
        
        MatriculaVehiculoEntity matricula = matriculaRepository.findByVehiculoPlacaAndAnio(placa, anioActual)
            .orElseThrow(() -> new ValidationException("placa", placa, "Matrícula no encontrada para el año actual"));
        
        // Actualizar estado
        matricula.setEstado(MatriculaVehiculoEntity.EstadoMatricula.valueOf(request.getEstado().name()));
        MatriculaVehiculoEntity savedEntity = matriculaRepository.save(matricula);
        
        // Guardar observaciones si existen
        if (request.getObservaciones() != null && !request.getObservaciones().isEmpty()) {
            for (String obs : request.getObservaciones()) {
                ObservacionMatriculaEntity observacion = new ObservacionMatriculaEntity();
                observacion.setMatricula(savedEntity);
                observacion.setObservacion(obs);
                observacion.setFechaCreacion(LocalDateTime.now());
                observacionRepository.save(observacion);
            }
        }
        
        return matriculaMapper.toResponse(savedEntity);
    }
    
    @Override
    public MatriculaDetalleResponse getMatriculaDetalle(String placa) {
        int anioActual = LocalDate.now().getYear();
        
        MatriculaVehiculoEntity matricula = matriculaRepository.findByVehiculoPlacaAndAnio(placa, anioActual)
            .orElseThrow(() -> new ValidationException("placa", placa, "Matrícula no encontrada para el año actual"));
        
        var observaciones = observacionRepository.findByMatriculaIdMatriculaOrderByFechaCreacionDesc(matricula.getIdMatricula());
        
        return matriculaDetalleMapper.toDetalleResponse(matricula, rubroServicio.getRubros(placa, null, null), observaciones);
    }
}