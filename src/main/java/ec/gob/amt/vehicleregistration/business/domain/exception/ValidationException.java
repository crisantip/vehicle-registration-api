package ec.gob.amt.vehicleregistration.business.domain.exception;

import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {
    private final String campo;
    private final String valorRecibido;
    
    public ValidationException(String campo, String valorRecibido, String mensaje) {
        super(mensaje);
        this.campo = campo;
        this.valorRecibido = valorRecibido;
    }
}