package vic.aplicacion;

import vic.dominio.DatoInvalidoException;
import vic.dominio.Regla;
import vic.dominio.TipoDato;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.regex.Pattern;

/** ÚNICA clase que decide si un registro es válido. Si una regla falla, se corrige aquí. */
public class Validador {
    private static final Pattern DIEZ_DIGITOS = Pattern.compile("\\d{10}");
    private static final Pattern HORA = Pattern.compile("([01]?\\d|2[0-3]):[0-5]\\d");

    /** Lanza DatoInvalidoException en el primer problema que encuentre. */
    public static void validar(TipoDato tipo, Map<String, String> registro, int numero) throws DatoInvalidoException {
        for (Map.Entry<String, Regla> e : tipo.getEsquema().entrySet()) {
            String campo = e.getKey();
            String valor = registro.get(campo);
            if (valor == null || valor.isEmpty())
                throw new DatoInvalidoException(numero, campo, "falta el campo o está vacío");
            if (!cumple(e.getValue(), valor))
                throw new DatoInvalidoException(numero, campo,
                    "el valor '" + valor + "' no es válido, se espera " + e.getValue().getDescripcion());
        }
    }

    private static boolean cumple(Regla regla, String valor) {
        try {
            switch (regla) {
                case ENTERO:   return Integer.parseInt(valor) > 0;
                case DECIMAL:  double d = Double.parseDouble(valor);
                               return !Double.isNaN(d) && !Double.isInfinite(d) && d > 0;
                case CEDULA:
                case TELEFONO: return DIEZ_DIGITOS.matcher(valor).matches();
                case FECHA:    LocalDate.parse(valor); return true;
                case HORA:     return HORA.matcher(valor).matches();
                default:       return true; // TEXTO: ya se comprobó que no está vacío
            }
        } catch (NumberFormatException | DateTimeParseException ex) {
            return false;
        }
    }
}
