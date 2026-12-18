package vic.dominio;

public class Configuracion {
    // Atributos
    private final String tipoArchivo;
    private final String nombreArchivo;
    private final String tipoSalida;
    private final String nombreArchivoHTML;
    private final String nombrePlantillaHTML;

    // Constructor
    public Configuracion(
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML) {
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

    // Métodos getters
    public String getTipoArchivo()         { return tipoArchivo; }
    public String getNombreArchivo()       { return nombreArchivo; }
    public String getTipoSalida()          { return tipoSalida; }
    public String getNombreArchivoHTML()   { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
}
