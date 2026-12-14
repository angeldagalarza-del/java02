import java.util.List;
import java.util.Map;

/** Contrato de todo lector: recibe el TEXTO de un archivo y devuelve una lista de registros (campo → valor). */
public interface Lector {
    List<Map<String, String>> parsear(String contenido) throws ArchivoException;
}
