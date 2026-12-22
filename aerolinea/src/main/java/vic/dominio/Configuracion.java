package vic.dominio;

import java.util.List;

public class Configuracion {
    // Atributos
    private final String tipoArchivo;
    private final String tipoSalida;
    private final String nombreArchivoHTML;
    private final String nombrePlantillaHTML;
    private final String nombreArchivoLog;
    private final List<ArchivoDeDatos> archivos;
    private final String DB_Database;
    private final String DB_User;
    private final String DB_Password;

    // Constructor
    public Configuracion(
            String tipoArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String nombreArchivoLog,
            List<ArchivoDeDatos> archivos) {
        this(tipoArchivo, tipoSalida, nombreArchivoHTML, nombrePlantillaHTML,
             nombreArchivoLog, archivos, "", "", "");
    }

    // Constructor con los datos de la base de datos
    public Configuracion(
            String tipoArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String nombreArchivoLog,
            List<ArchivoDeDatos> archivos,
            String DB_Database,
            String DB_User,
            String DB_Password) {
        this.tipoArchivo = tipoArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.nombreArchivoLog = nombreArchivoLog;
        this.archivos = archivos;
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos getters
    public String getTipoArchivo()         { return tipoArchivo; }
    public String getTipoSalida()          { return tipoSalida; }
    public String getNombreArchivoHTML()   { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getNombreArchivoLog()    { return nombreArchivoLog; }
    public List<ArchivoDeDatos> getArchivos() { return archivos; }
    public String getDB_Database()         { return DB_Database; }
    public String getDB_User()             { return DB_User; }
    public String getDB_Password()         { return DB_Password; }

    public boolean usaBD() {
        return tipoArchivo.equalsIgnoreCase("BD") || tipoArchivo.equalsIgnoreCase("MYSQL");
    }
}
