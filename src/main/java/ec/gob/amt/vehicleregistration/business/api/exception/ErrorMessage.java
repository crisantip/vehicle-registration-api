package ec.gob.amt.vehicleregistration.business.api.exception;

import lombok.Builder;

@Builder
public record ErrorMessage(
        String error,
        String message,
        Integer code
) {
}