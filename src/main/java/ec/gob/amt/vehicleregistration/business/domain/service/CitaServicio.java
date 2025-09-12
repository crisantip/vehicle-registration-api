package ec.gob.amt.vehicleregistration.business.domain.service;

import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;

public interface CitaServicio {
    
    CitaResponse crearCita(CitaRequest request);
}