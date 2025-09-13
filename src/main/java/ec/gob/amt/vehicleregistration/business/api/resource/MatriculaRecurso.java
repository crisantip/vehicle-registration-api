package ec.gob.amt.vehicleregistration.business.api.resource;

import ec.gob.amt.vehicleregistration.api.MatriculasApi;
import ec.gob.amt.vehicleregistration.business.domain.service.MatriculaServicio;
import ec.gob.amt.vehicleregistration.model.MatriculaDetalleResponse;
import ec.gob.amt.vehicleregistration.model.MatriculaEstadoRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaRequest;
import ec.gob.amt.vehicleregistration.model.MatriculaResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@AllArgsConstructor
public class MatriculaRecurso implements MatriculasApi {

    private final MatriculaServicio matriculaServicio;

    @PreAuthorize("hasAuthority('MATRICULAS_CREAR')")
    @Override
    public ResponseEntity<MatriculaResponse> createMatricula(MatriculaRequest matriculaRequest) {
        var matricula = matriculaServicio.createMatricula(matriculaRequest);
        return new ResponseEntity<>(matricula, CREATED);
    }

    @PreAuthorize("hasAuthority('MATRICULAS_ACTUALIZAR')")
    @Override
    public ResponseEntity<MatriculaResponse> updateMatriculaEstado(String placa, MatriculaEstadoRequest matriculaEstadoRequest) {
        var matricula = matriculaServicio.updateMatriculaEstado(placa, matriculaEstadoRequest);
        return ResponseEntity.ok(matricula);
    }

    @PreAuthorize("hasAuthority('MATRICULAS_LISTAR')")
    @Override
    public ResponseEntity<MatriculaDetalleResponse> getMatriculaDetalle(String placa) {
        var detalle = matriculaServicio.getMatriculaDetalle(placa);
        return ResponseEntity.ok(detalle);
    }
}