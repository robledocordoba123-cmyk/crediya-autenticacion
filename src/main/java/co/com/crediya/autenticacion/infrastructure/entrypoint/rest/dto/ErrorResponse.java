package co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        int estado,
        String mensaje,
        List<String> errores,
        LocalDateTime fecha) {

    public static ErrorResponse de(int estado, String mensaje, List<String> errores) {
        return new ErrorResponse(estado, mensaje, errores, LocalDateTime.now());
    }
}
