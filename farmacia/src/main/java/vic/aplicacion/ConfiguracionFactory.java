package vic.aplicacion;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import vic.dominio.Configuracion;
import vic.infraestructura.Archivos;

import java.io.IOException;

public class ConfiguracionFactory {

    public static Configuracion get() {
        return get("config.json");
    }

    public static Configuracion get(String rutaArchivoJson) {
        try {
            String contenido = Archivos.leerTexto(rutaArchivoJson);
            JsonElement raiz = JsonParser.parseString(contenido);
            // Acepta un objeto { ... } o un arreglo con un objeto [ { ... } ]
            JsonObject campos = raiz.isJsonArray()
                    ? raiz.getAsJsonArray().get(0).getAsJsonObject()
                    : raiz.getAsJsonObject();

            return new Configuracion(
                    leerCampo(campos, "tipoArchivo"),
                    leerCampo(campos, "nombreArchivo"),
                    leerCampo(campos, "tipoSalida"),
                    leerCampo(campos, "nombreArchivoHTML"),
                    leerCampo(campos, "nombrePlantillaHTML"));
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException(
                    "Error al cargar la configuración desde '" + rutaArchivoJson + "': " + e.getMessage(), e);
        }
    }

    private static String leerCampo(JsonObject json, String clave) {
        JsonElement valor = json.get(clave);
        if (valor == null || valor.isJsonNull() || valor.getAsString().isBlank()) {
            throw new IllegalArgumentException("falta el campo obligatorio '" + clave + "'");
        }
        return valor.getAsString().trim();
    }
}
