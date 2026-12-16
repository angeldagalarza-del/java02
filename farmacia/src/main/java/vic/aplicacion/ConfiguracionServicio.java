package vic.aplicacion;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import vic.dominio.Configuracion;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// Carga una configuración desde cualquier archivo JSON.
// Acepta un objeto { ... } o un arreglo [ { ... } ] (usa el primer elemento).
public class ConfiguracionServicio {

    public static Configuracion cargar(String rutaArchivo) {
        try {
            String contenido = Files.readString(Path.of(rutaArchivo), StandardCharsets.UTF_8);
            JsonElement raiz = JsonParser.parseString(contenido);

            JsonObject json;
            if (raiz.isJsonArray()) {
                if (raiz.getAsJsonArray().isEmpty()) {
                    throw new IllegalArgumentException("El arreglo de configuración está vacío");
                }
                json = raiz.getAsJsonArray().get(0).getAsJsonObject();
            } else {
                json = raiz.getAsJsonObject();
            }

            return new Configuracion(
                    leerCampo(json, "tipoArchivo"),
                    leerCampo(json, "nombreArchivo"),
                    leerCampo(json, "tipoSalida"),
                    leerCampo(json, "nombreArchivoHTML"),
                    leerCampo(json, "nombrePlantillaHTML"));
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuración JSON: " + rutaArchivo, e);
        }
    }

    private static String leerCampo(JsonObject json, String clave) {
        JsonElement valor = json.get(clave);
        if (valor == null || valor.isJsonNull()) {
            throw new IllegalArgumentException("Falta el campo obligatorio en el JSON: " + clave);
        }
        return valor.getAsString();
    }
}
