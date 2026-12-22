package vic.infraestructura;

import vic.dominio.ArchivoException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Lee texto plano tipo tabla: la 1.ª línea son los nombres de los campos y cada línea siguiente un registro.
 * Separador: ; o , o tabulación. Se ignoran líneas vacías y las que empiezan con #.
 */
public class RepositorioTXT implements Repositorio {
    // Atributos
    private final String nombreArchivo;

    // Constructor
    public RepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Map<String, String>> getAll() throws ArchivoException {
        String contenido = Archivos.leerTexto(nombreArchivo);
        List<String> lineas = new ArrayList<>();
        for (String l : contenido.split("\\r?\\n")) {
            String t = l.trim();
            if (!t.isEmpty() && !t.startsWith("#")) lineas.add(t);
        }
        if (lineas.size() < 2)
            throw new ArchivoException("El archivo de texto '" + nombreArchivo
                + "' necesita una línea de encabezado y al menos un registro.");

        String encabezado = lineas.get(0);
        String sep = encabezado.contains(";") ? ";" : encabezado.contains(",") ? "," : encabezado.contains("\t") ? "\t" : null;
        if (sep == null)
            throw new ArchivoException("No se reconoce el separador del encabezado de '" + nombreArchivo
                + "' (use ; , o tabulación).");

        String[] campos = encabezado.split(Pattern.quote(sep), -1);
        List<Map<String, String>> lista = new ArrayList<>();
        for (int i = 1; i < lineas.size(); i++) {
            String[] valores = lineas.get(i).split(Pattern.quote(sep), -1);
            Map<String, String> m = new LinkedHashMap<>();
            // Si faltan columnas, el campo queda sin definir y el Validador lo reportará.
            for (int j = 0; j < campos.length && j < valores.length; j++) m.put(campos[j].trim(), valores[j]);
            lista.add(m);
        }
        return lista;
    }
}
