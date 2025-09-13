package ec.gob.amt.vehicleregistration.business.api.resource;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PreAuthorize("hasAuthority('CITAS_LISTAR')")
    @Override
    public ResponseEntity<List<CitaResponse>> getCitas() {
        var citas = citaServicio.getCitas();
        if (citas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(citas);
    }

    @PreAuthorize("hasAuthority('CITAS_CREAR')")
    @Override
    public ResponseEntity<CitaResponse> createCita(CitaRequest citaRequest) {
        var cita = citaServicio.createCita(citaRequest);
        return new ResponseEntity<>(cita, CREATED);
    }

    @PreAuthorize("hasAuthority('CITAS_ELIMINAR')")
    @Override
    public ResponseEntity<Void> deleteCita(Integer id) {
        citaServicio.deleteCita(id);
        return ResponseEntity.ok().build();
    }
}