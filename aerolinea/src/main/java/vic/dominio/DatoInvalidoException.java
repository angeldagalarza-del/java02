package vic.dominio;

/** Problema con UN registro: falta un campo o su valor no es válido. */
public class DatoInvalidoException extends AerolineaException {
    public DatoInvalidoException(int registro, String campo, String motivo) {
        super("registro " + registro + ", campo '" + campo + "': " + motivo);
    }
}
