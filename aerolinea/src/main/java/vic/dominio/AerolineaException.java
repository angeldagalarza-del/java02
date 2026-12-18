package vic.dominio;

/** Excepción base de la aplicación: todo error "esperado" hereda de aquí. */
public class AerolineaException extends Exception {
    public AerolineaException(String mensaje) { super(mensaje); }
    public AerolineaException(String mensaje, Throwable causa) { super(mensaje, causa); }
}
