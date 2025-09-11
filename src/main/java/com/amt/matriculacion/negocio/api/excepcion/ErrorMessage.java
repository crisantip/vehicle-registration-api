package com.amt.matriculacion.negocio.api.excepcion;

import lombok.Builder;

@Builder
public record ErrorMessage(
        String error,
        String message,
        Integer code
) {
}