package GeekManga.backend.validacion;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RunValidoValidator implements ConstraintValidator<RunValido, String> {

    @Override
    public boolean isValid(String run, ConstraintValidatorContext context) {
        if (run == null || run.isBlank()) {
            return true;
        }
        return ReglasUsuario.runValido(run);
    }
}
