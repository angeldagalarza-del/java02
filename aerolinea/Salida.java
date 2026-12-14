import java.util.List;

/** Contrato de todo "medio de salida". El resto del programa NO sabe si se imprime, se guarda o se hace HTML. */
public interface Salida {
    void mostrar(String titulo, List<?> elementos);
    void error(String mensaje);
    void cerrar();
}
