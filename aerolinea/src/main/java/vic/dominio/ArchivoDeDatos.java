package vic.dominio;

/** Un archivo de datos que la aplicación debe leer: su nombre (cualquiera) y qué tipo de datos contiene. */
public class ArchivoDeDatos {
    private final String nombreArchivo;
    private final String tipoDato;

    public ArchivoDeDatos(String nombreArchivo, String tipoDato) {
        this.nombreArchivo = nombreArchivo;
        this.tipoDato = tipoDato;
    }

    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoDato() { return tipoDato; }
}
