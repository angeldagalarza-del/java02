package vic.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class Configuracion {
    // Constante con la ruta de tu archivo JSON de configuración
    private static final String ARCHIVOCONFIG = "config.json";

    // Atributos
    private String tipoEntrada;
    private String nombreArchivo;
    private String tipoSalida;
    private String plantillaHTML;
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    // Constructor vacío (lee el archivo JSON)
    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoEntrada = fila.get("tipoEntrada").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();
            this.DB_Database = fila.get("DB_Database").getAsString();
            this.DB_User = fila.get("DB_User").getAsString();
            this.DB_Password = fila.get("DB_Password").getAsString();
        } catch (Exception e) {
            String mensaje = "Error al leer el archivo de configuracion";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Constructores con parámetros
    public Configuracion(String tipoEntrada, String nombreArchivo, String tipoSalida, String plantillaHTML, String DB_Database) {
        this.tipoEntrada = tipoEntrada;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.plantillaHTML = plantillaHTML;
        this.DB_Database = DB_Database;
    }

    public Configuracion(String tipoEntrada, String nombreArchivo, String tipoSalida, String plantillaHTML, String DB_Database, String DB_User) {
        this(tipoEntrada, nombreArchivo, tipoSalida, plantillaHTML, DB_Database);
        this.DB_User = DB_User;
    }

    // Métodos getters
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoEntrada() { return tipoEntrada; }
    public String getTipoSalida() { return tipoSalida; }
    public String getPlantillaHTML() { return plantillaHTML; }
    public String getDB_Database() { return DB_Database; }
    public String getDB_User() { return DB_User; }
    public String getDB_Password() { return DB_Password; }
}
