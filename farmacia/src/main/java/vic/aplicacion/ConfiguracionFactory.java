package vic.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import vic.dominio.Configuracion;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {

    // Lee config.json (un arreglo) y devuelve la primera configuración
    public static Configuracion get() {
        try {
            String contenido = Files.readString(Path.of("config.json"), StandardCharsets.UTF_8);
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement elemento : datos) {
                JsonObject campos = elemento.getAsJsonObject();
                return new Configuracion(
                        campos.get("tipoArchivo").getAsString(),
                        campos.get("nombreArchivo").getAsString(),
                        campos.get("tipoSalida").getAsString(),
                        campos.get("nombreArchivoHTML").getAsString(),
                        campos.get("nombrePlantillaHTML").getAsString());
            }
            throw new IllegalStateException("config.json no contiene ninguna configuración");
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Error al leer config.json: " + e.getMessage(), e);
        }
    }
}
