package vic.dominio;

/** Problema con el ARCHIVO completo: no existe, no se puede leer, está vacío o mal formado. */
public class ArchivoException extends AerolineaException {
    public ArchivoException(String mensaje) { super(mensaje); }
    public ArchivoException(String mensaje, Throwable causa) { super(mensaje, causa); }
}
