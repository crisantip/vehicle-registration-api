package ec.gob.amt.vehicleregistration.business.api.resource;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import ec.gob.amt.vehicleregistration.api.RubrosApi;
import ec.gob.amt.vehicleregistration.business.domain.service.RubroServicio;
import ec.gob.amt.vehicleregistration.model.RubroVehiculo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@AllArgsConstructor
public class RubroRecurso implements RubrosApi {

    private final RubroServicio rubroServicio;

    @PreAuthorize("hasAuthority('RUBROS_LISTAR')")
    @Override
    public ResponseEntity<List<RubroVehiculo>> getRubros(String placa, String tipo, String estado) {
        try {
            var rubros = rubroServicio.getRubros(placa, tipo, estado);
            if (rubros.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(rubros);
        } catch (Exception e) {
            log.error("Error al obtener los rubros para el vehiculo.", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
