package vic.aplicacion;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import vic.dominio.Configuracion;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionService {

    public Configuracion cargar(String rutaArchivoJson) {
        try {
            String contenido = Files.readString(Path.of(rutaArchivoJson), StandardCharsets.UTF_8);
            JsonObject json = JsonParser.parseString(contenido).getAsJsonObject();

            String tipoArchivo = leerCampoObligatorio(json, "tipoArchivo");
            String nombreArchivo = leerCampoObligatorio(json, "nombreArchivo");
            String tipoSalida = leerCampoObligatorio(json, "tipoSalida");
            String nombreArchivoHTML = leerCampoObligatorio(json, "nombreArchivoHTML");
            String nombrePlantillaHTML = leerCampoObligatorio(json, "nombrePlantillaHTML");

            return new Configuracion(
                tipoArchivo,
                nombreArchivo,
                tipoSalida,
                nombreArchivoHTML,
                nombrePlantillaHTML
            );
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar la configuración desde " + rutaArchivoJson, e);
        }
    }

    private String leerCampoObligatorio(JsonObject json, String clave) {
        JsonElement valor = json.get(clave);
        if (valor == null || valor.isJsonNull()) {
            throw new IllegalArgumentException("Falta el campo obligatorio en el JSON: " + clave);
        }
        return valor.getAsString();
    }
}
