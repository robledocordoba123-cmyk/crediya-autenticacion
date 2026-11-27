package co.com.crediya.autenticacion.domain.port;

import co.com.crediya.autenticacion.domain.model.Usuario;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {

    Mono<Usuario> guardar(Usuario usuario);

    Mono<Boolean> existePorCorreo(String correoElectronico);
}
