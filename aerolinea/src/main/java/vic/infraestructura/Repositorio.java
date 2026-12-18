package vic.infraestructura;

import vic.dominio.ArchivoException;

import java.util.List;
import java.util.Map;

/** Contrato de todo repositorio: lee un archivo y devuelve una lista de registros (campo → valor). */
public interface Repositorio {
    List<Map<String, String>> getAll() throws ArchivoException;
}
