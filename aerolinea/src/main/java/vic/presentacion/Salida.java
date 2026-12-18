package vic.presentacion;

import vic.dominio.ArchivoException;
import vic.dominio.Registro;

import java.util.List;

/** Contrato de todo "medio de salida". El resto del programa NO sabe si se imprime, se guarda o se hace HTML. */
public interface Salida {
    void mostrar(String titulo, List<? extends Registro> elementos);
    void error(String mensaje);
    /** Termina la salida (aquí es donde los medios que usan archivo lo escriben). */
    void cerrar() throws ArchivoException;
}
