import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.*;

/** Lee un archivo JSON (arreglo de objetos planos) y devuelve una lista de mapas. */
public class LectorJson {
    public static List<Map<String, String>> leer(String ruta) throws IOException {
        String texto = new String(Files.readAllBytes(Paths.get(ruta)), StandardCharsets.UTF_8);
        List<Map<String, String>> lista = new ArrayList<>();
        Matcher objeto = Pattern.compile("\\{([^{}]*)\\}").matcher(texto);
        Pattern par = Pattern.compile("\"([^\"]+)\"\\s*:\\s*(?:\"([^\"]*)\"|([^,\\s}]+))");
        while (objeto.find()) {
            Map<String, String> m = new LinkedHashMap<>();
            Matcher p = par.matcher(objeto.group(1));
            while (p.find()) m.put(p.group(1), p.group(2) != null ? p.group(2) : p.group(3));
            lista.add(m);
        }
        return lista;
    }
}
