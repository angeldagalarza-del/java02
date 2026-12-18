package vic.infraestructura;

import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import vic.dominio.ArchivoException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lee un archivo JSON (un arreglo de objetos planos) usando Gson. */
public class RepositorioJSON implements Repositorio {
    // Atributos
    private final String nombreArchivo;

    // Constructor
    public RepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Map<String, String>> getAll() throws ArchivoException {
        String contenido = Archivos.leerTexto(nombreArchivo);
        JsonElement raiz;
        try {
            raiz = JsonParser.parseString(contenido);
        } catch (JsonParseException e) {
            throw new ArchivoException("JSON mal formado en '" + nombreArchivo + "': " + e.getMessage(), e);
        }
        if (!raiz.isJsonArray())
            throw new ArchivoException("JSON mal formado en '" + nombreArchivo + "': debe ser un arreglo [ ... ].");

        JsonArray arreglo = raiz.getAsJsonArray();
        List<Map<String, String>> lista = new ArrayList<>();
        int numero = 0;
        for (JsonElement elemento : arreglo) {
            numero++;
            if (!elemento.isJsonObject())
                throw new ArchivoException("JSON mal formado en '" + nombreArchivo + "': el elemento "
                    + numero + " no es un objeto { ... } (¿coma de más?).");
            JsonObject objeto = elemento.getAsJsonObject();
            Map<String, String> registro = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> campo : objeto.entrySet()) {
                JsonElement valor = campo.getValue();
                if (valor.isJsonNull()) registro.put(campo.getKey(), "");
                else if (valor.isJsonPrimitive()) registro.put(campo.getKey(), valor.getAsString());
                else registro.put(campo.getKey(), valor.toString()); // anidado: el Validador lo rechazará
            }
            lista.add(registro);
        }
        if (lista.isEmpty())
            throw new ArchivoException("El JSON '" + nombreArchivo + "' no contiene ningún registro.");
        return lista;
    }
}
