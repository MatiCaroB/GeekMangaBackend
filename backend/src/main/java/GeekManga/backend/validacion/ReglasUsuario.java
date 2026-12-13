package GeekManga.backend.validacion;

/**
 * Reglas de negocio del cliente para los datos de un usuario (Anexo 1 del encargo).
 * Se usan en las validaciones de los DTO y al guardar el RUN.
 */
public final class ReglasUsuario {

    /** Solo se aceptan correos de estos dominios. */
    public static final String CORREO_PERMITIDO = "^[^@\\s]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$";
    public static final String MENSAJE_CORREO = "Solo se aceptan correos @duoc.cl, @profesor.duoc.cl o @gmail.com";

    private ReglasUsuario() {
    }

    /** "12.345.678-5 " -> "123456785" */
    public static String normalizarRun(String run) {
        return run == null ? null : run.replaceAll("[.\\-\\s]", "").toUpperCase();
    }

    /** Dígito verificador del RUN chileno (algoritmo módulo 11). */
    public static char calcularDv(String cuerpo) {
        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = multiplicador == 7 ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) return '0';
        if (resto == 10) return 'K';
        return (char) ('0' + resto);
    }

    /** RUN sin puntos ni guion, de 7 a 9 caracteres y con dígito verificador correcto. */
    public static boolean runValido(String run) {
        if (run == null) return false;
        String valor = run.trim().toUpperCase();
        if (!valor.matches("^\\d{6,8}[0-9K]$")) return false;
        return calcularDv(valor.substring(0, valor.length() - 1)) == valor.charAt(valor.length() - 1);
    }
}
