package co.com.crediya.autenticacion.infrastructure.entrypoint.rest;

import co.com.crediya.autenticacion.application.usecase.RegistrarUsuarioUseCase;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.ErrorResponse;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.RegistrarUsuarioRequest;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.UsuarioResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Registro de usuarios de CrediYa")
public class UsuarioController {

    private static final Logger log = LoggerFactory.getLogger(UsuarioController.class);

    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public UsuarioController(RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un nuevo usuario")
    @ApiResponse(responseCode = "201", description = "Usuario registrado")
    @ApiResponse(responseCode = "400", description = "Datos invalidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "El correo ya esta registrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Mono<UsuarioResponse> registrar(@RequestBody RegistrarUsuarioRequest request) {
        log.info("Solicitud de registro recibida para {}", request.correoElectronico());
        return registrarUsuarioUseCase.registrar(UsuarioMapper.aDominio(request))
                .map(UsuarioMapper::aRespuesta);
    }
}
