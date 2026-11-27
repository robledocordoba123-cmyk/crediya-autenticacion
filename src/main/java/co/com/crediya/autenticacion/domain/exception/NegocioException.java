package co.com.crediya.autenticacion.domain.exception;

public abstract class NegocioException extends RuntimeException {

    protected NegocioException(String mensaje) {
        super(mensaje);
    }
}
