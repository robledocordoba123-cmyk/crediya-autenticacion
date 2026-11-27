package co.com.crediya.autenticacion.application.usecase;

import co.com.crediya.autenticacion.domain.exception.DatosInvalidosException;
import co.com.crediya.autenticacion.domain.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowableOfType;

class ValidadorUsuarioTest {

    private final ValidadorUsuario validador = new ValidadorUsuario();

    @Test
    void aceptaUnUsuarioConDatosCorrectos() {
        assertThatCode(() -> validador.validar(usuario("ana@correo.com", new BigDecimal("2000000"))))
                .doesNotThrowAnyException();
    }

    @Test
    void rechazaCamposObligatoriosVacios() {
        Usuario sinDatos = new Usuario(null, " ", null, null, null, null, "", null);

        DatosInvalidosException ex = catchThrowableOfType(DatosInvalidosException.class,
                () -> validador.validar(sinDatos));

        assertThat(ex.getErrores()).hasSize(4);
    }

    @ParameterizedTest
    @ValueSource(strings = {"anacorreo.com", "ana@", "ana@correo", "@correo.com"})
    void rechazaCorreosConFormatoIncorrecto(String correo) {
        assertThatThrownBy(() -> validador.validar(usuario(correo, new BigDecimal("2000000"))))
                .isInstanceOf(DatosInvalidosException.class)
                .hasFieldOrPropertyWithValue("errores",
                        List.of("El correo_electronico no tiene un formato valido"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "15000000.01", "20000000"})
    void rechazaSalariosFueraDeRango(String salario) {
        assertThatThrownBy(() -> validador.validar(usuario("ana@correo.com", new BigDecimal(salario))))
                .isInstanceOf(DatosInvalidosException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "15000000"})
    void aceptaLosLimitesDelSalario(String salario) {
        assertThatCode(() -> validador.validar(usuario("ana@correo.com", new BigDecimal(salario))))
                .doesNotThrowAnyException();
    }

    private Usuario usuario(String correo, BigDecimal salario) {
        return new Usuario(null, "Ana", "Perez", LocalDate.of(2000, 1, 10),
                "Calle 1", "3001112233", correo, salario);
    }
}
