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

    // Constructor
    public Configuracion(
            String tipoArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String nombreArchivoLog,
            List<ArchivoDeDatos> archivos) {
        this.tipoArchivo = tipoArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.nombreArchivoLog = nombreArchivoLog;
        this.archivos = archivos;
    }

    // Métodos getters
    public String getTipoArchivo()         { return tipoArchivo; }
    public String getTipoSalida()          { return tipoSalida; }
    public String getNombreArchivoHTML()   { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getNombreArchivoLog()    { return nombreArchivoLog; }
    public List<ArchivoDeDatos> getArchivos() { return archivos; }
}
