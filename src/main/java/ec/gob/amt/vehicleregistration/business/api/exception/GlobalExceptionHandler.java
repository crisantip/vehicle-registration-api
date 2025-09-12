package ec.gob.amt.vehicleregistration.business.api.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import ec.gob.amt.vehicleregistration.model.ErrorValidacion;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorValidacion> handleConstraintViolation(ConstraintViolationException ex) {
        var violation = ex.getConstraintViolations().iterator().next();
        String campo = extractFieldName(violation.getPropertyPath().toString());
        String valorRecibido = String.valueOf(violation.getInvalidValue());
        String mensaje = violation.getMessage();
        
        ErrorValidacion error = new ErrorValidacion()
                .mensaje(mensaje)
                .campo(campo)
                .valorRecibido(valorRecibido);
        
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorValidacion> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String campo = ex.getName();
        String valorRecibido = String.valueOf(ex.getValue());
        String mensaje = "Formato inválido";
        
        ErrorValidacion error = new ErrorValidacion()
                .mensaje(mensaje)
                .campo(campo)
                .valorRecibido(valorRecibido);
        
        return ResponseEntity.badRequest().body(error);
    }

    private String extractFieldName(String propertyPath) {
        return propertyPath.contains(".") ? 
            propertyPath.substring(propertyPath.lastIndexOf('.') + 1) : propertyPath;
    }
    

}