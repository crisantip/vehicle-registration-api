package ec.gob.amt.vehicleregistration.business.domain.service;

import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;

import java.util.List;

public interface CitaServicio {
    
    List<CitaResponse> obtenerCitas();
    CitaResponse crearCita(CitaRequest request);
    void eliminarCita(Integer id);
}