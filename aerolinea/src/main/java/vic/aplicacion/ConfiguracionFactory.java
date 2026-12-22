package vic.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import vic.dominio.ArchivoDeDatos;
import vic.dominio.ArchivoException;
import vic.dominio.Configuracion;
import vic.infraestructura.Archivos;

import java.util.ArrayList;
import java.util.List;

public class ConfiguracionFactory {

    public static Configuracion get() throws ArchivoException {
        return get("config.json");
    }

    public static Configuracion get(String rutaArchivoJson) throws ArchivoException {
        String contenido = Archivos.leerTexto(rutaArchivoJson);
        try {
            JsonObject campos = JsonParser.parseString(contenido).getAsJsonObject();

            List<ArchivoDeDatos> archivos = new ArrayList<>();
            JsonElement lista = campos.get("archivos");
            if (lista == null || !lista.isJsonArray() || lista.getAsJsonArray().isEmpty())
                throw new IllegalArgumentException("falta la lista 'archivos' (al menos uno)");
            JsonArray arreglo = lista.getAsJsonArray();
            for (JsonElement e : arreglo) {
                JsonObject a = e.getAsJsonObject();
                archivos.add(new ArchivoDeDatos(leerCampo(a, "nombreArchivo"), leerCampo(a, "tipoDato")));
            }

            // "tipoEntrada" (como en farmacia) tiene prioridad sobre "tipoArchivo"
            String tipoEntrada = opcional(campos, "tipoEntrada", opcional(campos, "tipoArchivo", "AUTO"));

            return new Configuracion(
                    tipoEntrada,
                    leerCampo(campos, "tipoSalida"),
                    leerCampo(campos, "nombreArchivoHTML"),
                    leerCampo(campos, "nombrePlantillaHTML"),
                    opcional(campos, "nombreArchivoLog", "salida.log"),
                    archivos,
                    opcional(campos, "DB_Database", ""),
                    opcional(campos, "DB_User", ""),
                    opcional(campos, "DB_Password", ""));
        } catch (JsonParseException | IllegalStateException | IllegalArgumentException e) {
            throw new ArchivoException(
                    "Error al cargar la configuración desde '" + rutaArchivoJson + "': " + e.getMessage(), e);
        }
    }

    private static String leerCampo(JsonObject json, String clave) {
        JsonElement valor = json.get(clave);
        if (valor == null || valor.isJsonNull() || valor.getAsString().isBlank())
            throw new IllegalArgumentException("falta el campo obligatorio '" + clave + "'");
        return valor.getAsString().trim();
    }

    private static String opcional(JsonObject json, String clave, String porDefecto) {
        JsonElement valor = json.get(clave);
        return (valor == null || valor.isJsonNull() || valor.getAsString().isBlank())
                ? porDefecto : valor.getAsString().trim();
    }
}
