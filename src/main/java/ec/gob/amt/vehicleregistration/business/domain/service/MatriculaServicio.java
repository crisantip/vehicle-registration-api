package ec.gob.amt.vehicleregistration.business.domain.service;

import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponse;
import ec.gob.amt.vehicleregistration.model.MatriculaEstadoRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaResponse;

public interface MatriculaServicio {
    
    MatriculaResponse createMatricula(MatriculaRequest request);
    MatriculaResponse updateMatriculaEstado(String placa, MatriculaEstadoRequest request);
    MatriculaDetalleResponse getMatriculaDetalle(String placa);
}