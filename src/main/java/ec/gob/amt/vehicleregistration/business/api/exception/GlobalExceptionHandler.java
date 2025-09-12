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
import ec.gob.amt.vehicleregistration.model.ValidationError;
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
    public ResponseEntity<ValidationError> handleConstraintViolation(ConstraintViolationException ex) {
        var violation = ex.getConstraintViolations().iterator().next();
        String campo = extractFieldName(violation.getPropertyPath().toString());
        String valorRecibido = String.valueOf(violation.getInvalidValue());
        String mensaje = violation.getMessage();
        
        ValidationError error = new ValidationError()
                .message(mensaje)
                .field(campo)
                .receivedValue(valorRecibido);
        
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResponseEntity<List<ValidationError>> handlerValidationExceptions(MethodArgumentNotValidException ex) {
        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new ValidationError()
                        .message(error.getDefaultMessage())
                        .field(error.getField())
                        .receivedValue(String.valueOf(error.getRejectedValue()))
                )
                .collect(Collectors.toList());
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ValidationError> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String campo = ex.getName();
        String valorRecibido = String.valueOf(ex.getValue());
        String mensaje = "Formato inválido";
        
        ValidationError error = new ValidationError()
                .message(mensaje)
                .field(campo)
                .receivedValue(valorRecibido);
        
        return ResponseEntity.badRequest().body(error);
    }
    
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ValidationError> handleValidation(ValidationException ex) {
        ValidationError error = new ValidationError()
                .message(ex.getMessage())
                .field(ex.getCampo())
                .receivedValue(ex.getValorRecibido());
        
        return ResponseEntity.badRequest().body(error);
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ValidationError> handleIllegalArgument(IllegalArgumentException ex) {
        ValidationError error = new ValidationError()
                .message(ex.getMessage())
                .field("validacion")
                .receivedValue("");
        
        return ResponseEntity.badRequest().body(error);
    }
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<BusinessError> handleBusiness(BusinessException ex) {
        BusinessError error = new BusinessError(ex.getMessage());
        return ResponseEntity.unprocessableEntity().body(error);
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ValidationError> handleIllegalState(IllegalStateException ex) {
        ValidationError error = new ValidationError()
                .message(ex.getMessage())
                .field("estado")
                .receivedValue("");
        
        return ResponseEntity.unprocessableEntity().body(error);
    }

    private String extractFieldName(String propertyPath) {
        return propertyPath.contains(".") ? 
            propertyPath.substring(propertyPath.lastIndexOf('.') + 1) : propertyPath;
    }
}