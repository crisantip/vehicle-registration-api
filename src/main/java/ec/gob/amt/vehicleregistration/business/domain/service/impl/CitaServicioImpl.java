package ec.gob.amt.vehicleregistration.business.domain.service.impl;

import ec.gob.amt.vehicleregistration.business.data.model.entities.CitaEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.PropietarioEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.VehiculoEntity;
import ec.gob.amt.vehicleregistration.business.data.repository.CitaRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.PropietarioRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.VehiculoRepository;
import ec.gob.amt.vehicleregistration.business.domain.exception.BusinessException;
import ec.gob.amt.vehicleregistration.business.domain.exception.ValidationException;
import ec.gob.amt.vehicleregistration.business.domain.mapper.CitaMapper;
import ec.gob.amt.vehicleregistration.business.domain.service.CitaServicio;
import ec.gob.amt.vehicleregistration.business.domain.service.RubroServicio;
import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
@AllArgsConstructor
public class CitaServicioImpl implements CitaServicio {

    private final CitaRepository citaRepository;
    private final PropietarioRepository propietarioRepository;
    private final VehiculoRepository vehiculoRepository;
    private final CitaMapper citaMapper;
    private final RubroServicio rubroServicio;
    
    private static final DateTimeFormatter FECHA_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public List<CitaResponse> getCitas() {
        return citaRepository.findAll().stream()
                .map(citaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CitaResponse createCita(CitaRequest request) {

        rubroServicio.validarRubrosPendientes(request.getPlaca());
        validarFechaValida(request.getFecha());

        PropietarioEntity propietario = propietarioRepository.findById(request.getCedula())
            .orElseThrow(() -> new ValidationException("cedula", request.getCedula(), "Propietario no encontrado"));
        VehiculoEntity vehiculo = vehiculoRepository.findById(request.getPlaca())
            .orElseThrow(() -> new ValidationException("placa", request.getPlaca(), "Vehículo no encontrado"));
        
        CitaEntity entity = new CitaEntity();
        entity.setPropietario(propietario);
        entity.setVehiculo(vehiculo);
        entity.setFecha(LocalDate.parse(request.getFecha(), FECHA_FORMATTER));
        entity.setHora(LocalTime.of(request.getHora(), 0));
        
        CitaEntity savedEntity = citaRepository.save(entity);
        return citaMapper.toResponse(savedEntity);
    }
    
    @Override
    public void deleteCita(Integer id) {
        if (!citaRepository.existsById(id)) {
            throw new ValidationException("id", String.valueOf(id), "Cita no encontrada");
        }
        citaRepository.deleteById(id);
    }
    
    private void validarFechaValida(String fecha) {
        try {
            LocalDate.parse(fecha, FECHA_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new ValidationException("fecha", fecha, "No se puede convertir el valor a una fecha válida");
        }
    }


}