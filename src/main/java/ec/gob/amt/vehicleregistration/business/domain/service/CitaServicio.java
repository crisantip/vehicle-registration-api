package ec.gob.amt.vehicleregistration.business.domain.service;

import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;

import java.util.List;

public interface CitaServicio {
    
    List<CitaResponse> getCitas();
    CitaResponse createCita(CitaRequest request);
    void deleteCita(Integer id);
}