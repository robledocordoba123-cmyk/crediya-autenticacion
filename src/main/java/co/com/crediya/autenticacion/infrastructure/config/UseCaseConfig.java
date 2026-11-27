package co.com.crediya.autenticacion.infrastructure.config;

import co.com.crediya.autenticacion.application.usecase.RegistrarUsuarioUseCase;
import co.com.crediya.autenticacion.application.usecase.ValidadorUsuario;
import co.com.crediya.autenticacion.domain.port.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ValidadorUsuario validadorUsuario() {
        return new ValidadorUsuario();
    }

    @Bean
    public RegistrarUsuarioUseCase registrarUsuarioUseCase(UsuarioRepository usuarioRepository,
                                                           ValidadorUsuario validadorUsuario) {
        return new RegistrarUsuarioUseCase(usuarioRepository, validadorUsuario);
    }
}
