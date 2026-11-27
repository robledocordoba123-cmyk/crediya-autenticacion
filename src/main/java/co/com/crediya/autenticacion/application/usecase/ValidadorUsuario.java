package co.com.crediya.autenticacion.application.usecase;

import co.com.crediya.autenticacion.domain.exception.DatosInvalidosException;
import co.com.crediya.autenticacion.domain.model.Usuario;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ValidadorUsuario {

    private static final BigDecimal SALARIO_MINIMO = BigDecimal.ZERO;
    private static final BigDecimal SALARIO_MAXIMO = new BigDecimal("15000000");
    private static final Pattern FORMATO_CORREO =
            Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-zA-Z]{2,}$");

    public void validar(Usuario usuario) {
        List<String> errores = new ArrayList<>();

        validarObligatorio(usuario.nombres(), "nombres", errores);
        validarObligatorio(usuario.apellidos(), "apellidos", errores);
        validarCorreo(usuario.correoElectronico(), errores);
        validarSalario(usuario.salarioBase(), errores);

        if (!errores.isEmpty()) {
            throw new DatosInvalidosException(errores);
        }
    }

    private void validarObligatorio(String valor, String campo, List<String> errores) {
        if (valor == null || valor.isBlank()) {
            errores.add("El campo " + campo + " es obligatorio");
        }
    }

    private void validarCorreo(String correo, List<String> errores) {
        if (correo == null || correo.isBlank()) {
            errores.add("El campo correo_electronico es obligatorio");
        } else if (!FORMATO_CORREO.matcher(correo).matches()) {
            errores.add("El correo_electronico no tiene un formato valido");
        }
    }

    private void validarSalario(BigDecimal salario, List<String> errores) {
        if (salario == null) {
            errores.add("El campo salario_base es obligatorio");
        } else if (salario.compareTo(SALARIO_MINIMO) < 0 || salario.compareTo(SALARIO_MAXIMO) > 0) {
            errores.add("El salario_base debe estar entre 0 y 15000000");
        }
    }
}
