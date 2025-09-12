package ec.gob.amt.vehicleregistration.business.api.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import ec.gob.amt.vehicleregistration.business.domain.exception.BusinessError;
import ec.gob.amt.vehicleregistration.business.domain.exception.BusinessException;
import ec.gob.amt.vehicleregistration.business.domain.exception.ValidationException;
import ec.gob.amt.vehicleregistration.model.ErrorValidacion;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler(BadRequestException.class)
    @ResponseBody
    public ErrorMessage badRequest(Throwable exception) {
        return new ErrorMessage(exception.toString(), exception.getMessage(), BAD_REQUEST.value());
    }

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResponseEntity<List<ErrorValidacion>> handlerValidationExceptions(MethodArgumentNotValidException ex) {
        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new ErrorValidacion()
                        .mensaje(error.getDefaultMessage())
                        .campo(error.getField())
                        .valorRecibido(String.valueOf(error.getRejectedValue()))
                )
                .collect(Collectors.toList());
        return ResponseEntity.badRequest().body(errors);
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
    
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorValidacion> handleValidation(ValidationException ex) {
        ErrorValidacion error = new ErrorValidacion()
                .mensaje(ex.getMessage())
                .campo(ex.getCampo())
                .valorRecibido(ex.getValorRecibido());
        
        return ResponseEntity.badRequest().body(error);
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorValidacion> handleIllegalArgument(IllegalArgumentException ex) {
        ErrorValidacion error = new ErrorValidacion()
                .mensaje(ex.getMessage())
                .campo("validacion")
                .valorRecibido("");
        
        return ResponseEntity.badRequest().body(error);
    }
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<BusinessError> handleBusiness(BusinessException ex) {
        BusinessError error = new BusinessError(ex.getMessage());
        return ResponseEntity.unprocessableEntity().body(error);
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorValidacion> handleIllegalState(IllegalStateException ex) {
        ErrorValidacion error = new ErrorValidacion()
                .mensaje(ex.getMessage())
                .campo("estado")
                .valorRecibido("");
        
        return ResponseEntity.unprocessableEntity().body(error);
    }

    private String extractFieldName(String propertyPath) {
        return propertyPath.contains(".") ? 
            propertyPath.substring(propertyPath.lastIndexOf('.') + 1) : propertyPath;
    }
}