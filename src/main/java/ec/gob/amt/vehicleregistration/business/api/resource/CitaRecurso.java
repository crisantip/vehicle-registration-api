package ec.gob.amt.vehicleregistration.business.api.resource;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import ec.gob.amt.vehicleregistration.api.CitasApi;
import ec.gob.amt.vehicleregistration.business.domain.service.CitaServicio;
import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static org.springframework.http.HttpStatus.CREATED;

@Slf4j
@RestController
@AllArgsConstructor
public class CitaRecurso implements CitasApi {

    private final CitaServicio citaServicio;

    @Override
    public ResponseEntity<List<CitaResponse>> getCitas() {
        var citas = citaServicio.obtenerCitas();
        if (citas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(citas);
    }

    @Override
    public ResponseEntity<CitaResponse> createCita(CitaRequest citaRequest) {
        var cita = citaServicio.crearCita(citaRequest);
        return new ResponseEntity<>(cita, CREATED);
    }
    
    @Override
    public ResponseEntity<Void> deleteCita(Integer id) {
        citaServicio.eliminarCita(id);
        return ResponseEntity.ok().build();
    }
}