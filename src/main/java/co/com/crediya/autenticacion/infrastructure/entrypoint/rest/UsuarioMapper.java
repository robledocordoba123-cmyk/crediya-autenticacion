package co.com.crediya.autenticacion.infrastructure.entrypoint.rest;

import co.com.crediya.autenticacion.domain.model.Usuario;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.RegistrarUsuarioRequest;
import co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto.UsuarioResponse;

import java.util.Locale;

final class UsuarioMapper {

    private UsuarioMapper() {
    }

    static Usuario aDominio(RegistrarUsuarioRequest request) {
        return new Usuario(null, limpiar(request.nombres()), limpiar(request.apellidos()),
                request.fechaNacimiento(), limpiar(request.direccion()), limpiar(request.telefono()),
                limpiarCorreo(request.correoElectronico()), request.salarioBase());
    }

    static UsuarioResponse aRespuesta(Usuario usuario) {
        return new UsuarioResponse(usuario.id(), usuario.nombres(), usuario.apellidos(),
                usuario.fechaNacimiento(), usuario.direccion(), usuario.telefono(),
                usuario.correoElectronico(), usuario.salarioBase());
    }

    private static String limpiar(String valor) {
        return valor == null ? null : valor.trim();
    }

    private static String limpiarCorreo(String correo) {
        return correo == null ? null : correo.trim().toLowerCase(Locale.ROOT);
    }
}
