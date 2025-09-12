package ec.gob.amt.vehicleregistration.business.domain.service.impl;

import ec.gob.amt.vehicleregistration.business.data.model.entities.CitaEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.PropietarioEntity;
import ec.gob.amt.vehicleregistration.business.data.model.entities.VehiculoEntity;
import ec.gob.amt.vehicleregistration.business.data.repository.CitaRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.PropietarioRepository;
import ec.gob.amt.vehicleregistration.business.data.repository.VehiculoRepository;
import ec.gob.amt.vehicleregistration.business.domain.mapper.CitaMapper;
import ec.gob.amt.vehicleregistration.business.domain.service.CitaServicio;
import ec.gob.amt.vehicleregistration.business.domain.service.RubroServicio;
import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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
    public CitaResponse crearCita(CitaRequest request) {
        validarFechaValida(request.getFecha());
        validarHoraValida(request.getHora());
        validarRubrosPendientes(request.getPlaca());
        
        PropietarioEntity propietario = propietarioRepository.findById(request.getCedula())
            .orElseThrow(() -> new IllegalArgumentException("Propietario no encontrado"));
        VehiculoEntity vehiculo = vehiculoRepository.findById(request.getPlaca())
            .orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado"));
        
        CitaEntity entity = new CitaEntity();
        entity.setPropietario(propietario);
        entity.setVehiculo(vehiculo);
        entity.setFecha(LocalDate.parse(request.getFecha(), FECHA_FORMATTER));
        entity.setHora(LocalTime.parse(request.getHora()));
        
        CitaEntity savedEntity = citaRepository.save(entity);
        return citaMapper.toResponse(savedEntity);
    }
    
    private void validarFechaValida(String fecha) {
        try {
            LocalDate.parse(fecha, FECHA_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Fecha inválida: " + fecha);
        }
    }
    
    private void validarHoraValida(String hora) {
        try {
            LocalTime.parse(hora);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Hora inválida: " + hora);
        }
    }
    
    private void validarRubrosPendientes(String placa) {
        var rubrosPendientes = rubroServicio.obtenerRubros(placa, null, "PENDIENTE");
        if (!rubrosPendientes.isEmpty()) {
            throw new IllegalStateException("El vehículo tiene rubros pendientes de pago");
        }
    }
}