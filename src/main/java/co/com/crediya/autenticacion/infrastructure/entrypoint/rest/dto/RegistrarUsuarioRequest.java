package co.com.crediya.autenticacion.infrastructure.entrypoint.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RegistrarUsuarioRequest(
        @Schema(example = "Laura") String nombres,
        @Schema(example = "Gomez Rios") String apellidos,
        @JsonProperty("fecha_nacimiento") @Schema(example = "1998-04-15") LocalDate fechaNacimiento,
        @Schema(example = "Calle 10 # 45-20, Medellin") String direccion,
        @Schema(example = "3001234567") String telefono,
        @JsonProperty("correo_electronico") @Schema(example = "laura.gomez@correo.com") String correoElectronico,
        @JsonProperty("salario_base") @Schema(example = "2500000") BigDecimal salarioBase) {
}
