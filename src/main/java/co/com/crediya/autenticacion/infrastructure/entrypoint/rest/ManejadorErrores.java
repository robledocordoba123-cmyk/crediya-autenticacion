package co.com.crediya.autenticacion.infrastructure.entrypoint.rest;

import co.com.crediya.autenticacion.domain.exception.CorreoYaRegistradoException;
import co.com.crediya.autenticacion.domain.exception.DatosInvalidosException;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebInputException;

import java.util.List;

@RestControllerAdvice
public class ManejadorErrores {

    private static final Logger log = LoggerFactory.getLogger(ManejadorErrores.class);

    @ExceptionHandler(DatosInvalidosException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse datosInvalidos(DatosInvalidosException ex) {
        log.warn("Registro rechazado: {}", ex.getErrores());
        return ErrorResponse.de(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), ex.getErrores());
    }

    @ExceptionHandler(CorreoYaRegistradoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse correoRepetido(CorreoYaRegistradoException ex) {
        log.warn("Registro rechazado: el correo ya esta registrado");
        return ErrorResponse.de(HttpStatus.CONFLICT.value(), ex.getMessage(), List.of());
    }

    @ExceptionHandler(ServerWebInputException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse cuerpoInvalido(ServerWebInputException ex) {
        log.warn("Cuerpo de la peticion invalido: {}", ex.getReason());
        return ErrorResponse.de(HttpStatus.BAD_REQUEST.value(),
                "La peticion tiene datos con formato incorrecto (revisa fechas y numeros)", List.of());
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> errorDeRuta(ResponseStatusException ex) {
        HttpStatusCode estado = ex.getStatusCode();
        log.warn("Peticion no atendida: {} {}", estado.value(), ex.getReason());
        String mensaje = estado.value() == HttpStatus.METHOD_NOT_ALLOWED.value()
                ? "Metodo no permitido para esta ruta"
                : "El recurso solicitado no existe";
        return ResponseEntity.status(estado)
                .body(ErrorResponse.de(estado.value(), mensaje, List.of()));
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse errorInesperado(Exception ex) {
        log.error("Error inesperado", ex);
        return ErrorResponse.de(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocurrio un error inesperado, intenta mas tarde", List.of());
    }
}
