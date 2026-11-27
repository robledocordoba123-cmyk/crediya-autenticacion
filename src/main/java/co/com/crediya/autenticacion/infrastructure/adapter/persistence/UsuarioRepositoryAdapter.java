package co.com.crediya.autenticacion.infrastructure.adapter.persistence;

import co.com.crediya.autenticacion.domain.exception.CorreoYaRegistradoException;
import co.com.crediya.autenticacion.domain.model.Usuario;
import co.com.crediya.autenticacion.domain.port.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Repository
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private static final Logger log = LoggerFactory.getLogger(UsuarioRepositoryAdapter.class);

    private final UsuarioReactiveRepository repository;

    public UsuarioRepositoryAdapter(UsuarioReactiveRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Mono<Usuario> guardar(Usuario usuario) {
        return repository.save(aEntidad(usuario))
                .map(this::aDominio)
                .doOnSuccess(guardado -> log.info("Usuario guardado con id {}", guardado.id()))
                .onErrorMap(DataIntegrityViolationException.class,
                        error -> new CorreoYaRegistradoException(usuario.correoElectronico()));
    }

    @Override
    public Mono<Boolean> existePorCorreo(String correoElectronico) {
        return repository.existsByCorreoElectronico(correoElectronico);
    }

    private UsuarioEntity aEntidad(Usuario usuario) {
        return new UsuarioEntity(usuario.id(), usuario.nombres(), usuario.apellidos(),
                usuario.fechaNacimiento(), usuario.direccion(), usuario.telefono(),
                usuario.correoElectronico(), usuario.salarioBase());
    }

    private Usuario aDominio(UsuarioEntity entidad) {
        return new Usuario(entidad.id(), entidad.nombres(), entidad.apellidos(),
                entidad.fechaNacimiento(), entidad.direccion(), entidad.telefono(),
                entidad.correoElectronico(), entidad.salarioBase());
    }
}
