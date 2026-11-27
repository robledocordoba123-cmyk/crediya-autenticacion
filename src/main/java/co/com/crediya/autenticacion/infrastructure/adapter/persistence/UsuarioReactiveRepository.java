package co.com.crediya.autenticacion.infrastructure.adapter.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UsuarioReactiveRepository extends ReactiveCrudRepository<UsuarioEntity, Long> {

    Mono<Boolean> existsByCorreoElectronico(String correoElectronico);
}
