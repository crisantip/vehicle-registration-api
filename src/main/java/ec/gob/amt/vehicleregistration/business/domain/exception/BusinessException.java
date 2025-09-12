package ec.gob.amt.vehicleregistration.business.domain.exception;

public class BusinessException extends RuntimeException {
    
    public BusinessException(String mensaje) {
        super(mensaje);
    }
}