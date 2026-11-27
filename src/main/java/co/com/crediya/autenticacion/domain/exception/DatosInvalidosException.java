package co.com.crediya.autenticacion.domain.exception;

import java.util.List;

public class DatosInvalidosException extends NegocioException {

    private final List<String> errores;

    public DatosInvalidosException(List<String> errores) {
        super("Los datos del usuario no son validos");
        this.errores = List.copyOf(errores);
    }

    public List<String> getErrores() {
        return errores;
    }
}
