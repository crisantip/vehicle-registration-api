package com.amt.matriculacion.negocio.api.recurso;

import java.util.List;

import com.amt.matriculacion.api.RubrosApi;
import com.amt.matriculacion.negocio.dominio.servicio.RubroServicio;
import com.amt.matriculacion.model.RubroVehiculo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@AllArgsConstructor
public class RubroRecurso implements RubrosApi {

    private final RubroServicio rubroServicio;

    @Override
    public ResponseEntity<List<RubroVehiculo>> obtenerRubros(String placa, String tipo, String estado) {
        try {
            var rubros = rubroServicio.obtenerRubros(placa, tipo, estado);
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
