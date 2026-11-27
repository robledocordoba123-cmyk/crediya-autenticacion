package co.com.crediya.autenticacion.domain.exception;

public class CorreoYaRegistradoException extends NegocioException {

    public CorreoYaRegistradoException(String correo) {
        super("Ya existe un usuario registrado con el correo " + correo);
    }
}
