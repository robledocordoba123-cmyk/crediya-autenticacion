package co.com.crediya.autenticacion.infrastructure.adapter.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table("usuarios")
public record UsuarioEntity(
        @Id @Column("id") Long id,
        @Column("nombres") String nombres,
        @Column("apellidos") String apellidos,
        @Column("fecha_nacimiento") LocalDate fechaNacimiento,
        @Column("direccion") String direccion,
        @Column("telefono") String telefono,
        @Column("correo_electronico") String correoElectronico,
        @Column("salario_base") BigDecimal salarioBase) {
}
