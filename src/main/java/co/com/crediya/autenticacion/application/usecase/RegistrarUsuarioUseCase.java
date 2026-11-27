package co.com.crediya.autenticacion.application.usecase;

import co.com.crediya.autenticacion.domain.exception.CorreoYaRegistradoException;
import co.com.crediya.autenticacion.domain.model.Usuario;
import co.com.crediya.autenticacion.domain.port.UsuarioRepository;
import reactor.core.publisher.Mono;

public class RegistrarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final ValidadorUsuario validador;

    public RegistrarUsuarioUseCase(UsuarioRepository usuarioRepository, ValidadorUsuario validador) {
        this.usuarioRepository = usuarioRepository;
        this.validador = validador;
    }

    public Mono<Usuario> registrar(Usuario usuario) {
        return Mono.fromRunnable(() -> validador.validar(usuario))
                .then(Mono.defer(() -> usuarioRepository.existePorCorreo(usuario.correoElectronico())))
                .flatMap(existe -> {
                    if (Boolean.TRUE.equals(existe)) {
                        return Mono.error(new CorreoYaRegistradoException(usuario.correoElectronico()));
                    }
                    return usuarioRepository.guardar(usuario);
                });
    }
}
