import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Lee texto JSON: un arreglo de objetos planos. */
public class LectorJson implements Lector {
    @Override
    public List<Map<String, String>> parsear(String contenido) throws ArchivoException {
        String texto = contenido.trim();
        if (!texto.startsWith("[") || !texto.endsWith("]"))
            throw new ArchivoException("JSON mal formado: debe ser un arreglo que empiece con [ y termine con ].");
        if (cuenta(texto, '{') != cuenta(texto, '}'))
            throw new ArchivoException("JSON mal formado: las llaves { } no están balanceadas.");

        List<Map<String, String>> lista = new ArrayList<>();
        Matcher objeto = Pattern.compile("\\{([^{}]*)\\}").matcher(texto);
        Pattern par = Pattern.compile("\"([^\"]+)\"\\s*:\\s*(?:\"([^\"]*)\"|([^,\\s}]+))");
        while (objeto.find()) {
            Map<String, String> m = new LinkedHashMap<>();
            Matcher p = par.matcher(objeto.group(1));
            while (p.find()) m.put(p.group(1), p.group(2) != null ? p.group(2) : p.group(3));
            lista.add(m);
        }
        if (lista.isEmpty()) throw new ArchivoException("El JSON no contiene ningún registro.");
        return lista;
    }

    private static int cuenta(String texto, char c) {
        int n = 0;
        for (char x : texto.toCharArray()) if (x == c) n++;
        return n;
    }
}
