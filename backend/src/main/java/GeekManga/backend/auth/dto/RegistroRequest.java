package GeekManga.backend.auth.dto;

import GeekManga.backend.validacion.ReglasUsuario;
import GeekManga.backend.validacion.RunValido;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Datos que envía el formulario de registro de la tienda, con las reglas del cliente (Anexo 1).
 * No incluye el rol: todo usuario que se registra queda como USER (cliente).
 */
public record RegistroRequest(
        @NotBlank(message = "Se necesita el nombre")
        @Size(max = 50, message = "El nombre no puede superar 50 caracteres") String nombre,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(max = 100, message = "Los apellidos no pueden superar 100 caracteres") String apellidos,

        @NotBlank(message = "El RUN es obligatorio")
        @RunValido
        @Schema(example = "123456785") String run,

        @NotBlank(message = "El correo es obligatorio")
        @Size(max = 100, message = "El correo no puede superar 100 caracteres")
        @Pattern(regexp = ReglasUsuario.CORREO_PERMITIDO, flags = Pattern.Flag.CASE_INSENSITIVE,
                message = ReglasUsuario.MENSAJE_CORREO) String correo,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 4, max = 10, message = "La contraseña debe tener entre 4 y 10 caracteres") String password,

        @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
        @Schema(example = "2000-05-20") LocalDate fechaNacimiento,

        @NotBlank(message = "La región es obligatoria")
        @Size(max = 100) String region,

        @NotBlank(message = "La comuna es obligatoria")
        @Size(max = 100) String comuna,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(max = 300, message = "La dirección no puede superar 300 caracteres") String direccion) {
}
