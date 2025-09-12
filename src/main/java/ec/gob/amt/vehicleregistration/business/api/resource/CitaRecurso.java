package ec.gob.amt.vehicleregistration.business.api.resource;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import ec.gob.amt.vehicleregistration.api.CitasApi;
import ec.gob.amt.vehicleregistration.business.domain.service.CitaServicio;
import ec.gob.amt.vehicleregistration.model.CitaRequest;
import ec.gob.amt.vehicleregistration.model.CitaResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static org.springframework.http.HttpStatus.CREATED;

@Slf4j
@RestController
@AllArgsConstructor
public class CitaRecurso implements CitasApi {

    private final CitaServicio citaServicio;

    @Override
    public ResponseEntity<CitaResponse> createCita(CitaRequest citaRequest) {
        try {
            var cita = citaServicio.crearCita(citaRequest);
            return new ResponseEntity<>(cita, CREATED);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al crear cita: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (IllegalStateException e) {
            log.error("Error de estado al crear cita: {}", e.getMessage());
            return ResponseEntity.unprocessableEntity().build();
        } catch (Exception e) {
            log.error("Error interno al crear cita", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}