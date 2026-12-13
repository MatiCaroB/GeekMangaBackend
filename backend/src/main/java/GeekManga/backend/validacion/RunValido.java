package GeekManga.backend.validacion;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Valida un RUN chileno sin puntos ni guion (ej. 123456785), de 7 a 9 caracteres
 * y con su dígito verificador. Un valor vacío se deja pasar: de eso se encarga @NotBlank.
 */
@Documented
@Constraint(validatedBy = RunValidoValidator.class)
@Target({FIELD, METHOD, PARAMETER, ANNOTATION_TYPE})
@Retention(RUNTIME)
public @interface RunValido {

    String message() default "El RUN no es válido: escríbelo sin puntos ni guion (ej. 123456785) y revisa el dígito verificador";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
