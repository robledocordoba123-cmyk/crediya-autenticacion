package co.com.crediya.autenticacion.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Usuario(
        Long id,
        String nombres,
        String apellidos,
        LocalDate fechaNacimiento,
        String direccion,
        String telefono,
        String correoElectronico,
        BigDecimal salarioBase) {

    public Usuario conId(Long nuevoId) {
        return new Usuario(nuevoId, nombres, apellidos, fechaNacimiento,
                direccion, telefono, correoElectronico, salarioBase);
    }
}
