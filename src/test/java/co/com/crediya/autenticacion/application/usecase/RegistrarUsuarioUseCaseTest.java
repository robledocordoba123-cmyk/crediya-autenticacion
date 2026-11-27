package co.com.crediya.autenticacion.application.usecase;

import co.com.crediya.autenticacion.domain.exception.CorreoYaRegistradoException;
import co.com.crediya.autenticacion.domain.exception.DatosInvalidosException;
import co.com.crediya.autenticacion.domain.model.Usuario;
import co.com.crediya.autenticacion.domain.port.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegistrarUsuarioUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    private RegistrarUsuarioUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new RegistrarUsuarioUseCase(usuarioRepository, new ValidadorUsuario());
    }

    @Test
    void registraUsuarioCuandoElCorreoEstaLibre() {
        Usuario nuevo = usuario();
        when(usuarioRepository.existePorCorreo(nuevo.correoElectronico())).thenReturn(Mono.just(false));
        when(usuarioRepository.guardar(nuevo)).thenReturn(Mono.just(nuevo.conId(1L)));

        StepVerifier.create(useCase.registrar(nuevo))
                .expectNextMatches(guardado -> guardado.id() == 1L)
                .verifyComplete();
    }

    @Test
    void noRegistraSiElCorreoYaExiste() {
        Usuario nuevo = usuario();
        when(usuarioRepository.existePorCorreo(nuevo.correoElectronico())).thenReturn(Mono.just(true));

        StepVerifier.create(useCase.registrar(nuevo))
                .expectError(CorreoYaRegistradoException.class)
                .verify();

        verify(usuarioRepository, never()).guardar(any());
    }

    @Test
    void noConsultaLaBaseDeDatosSiLosDatosSonInvalidos() {
        Usuario invalido = new Usuario(null, "", "Perez", null, null, null, "correo-malo", null);

        StepVerifier.create(useCase.registrar(invalido))
                .expectError(DatosInvalidosException.class)
                .verify();

        verify(usuarioRepository, never()).existePorCorreo(any());
        verify(usuarioRepository, never()).guardar(any());
    }

    private Usuario usuario() {
        return new Usuario(null, "Carlos", "Lopez", LocalDate.of(1995, 6, 20),
                "Carrera 50 # 10-5", "3105556677", "carlos@correo.com", new BigDecimal("3500000"));
    }
}
