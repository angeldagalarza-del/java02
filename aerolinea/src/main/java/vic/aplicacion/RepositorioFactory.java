package vic.aplicacion;

import vic.dominio.ArchivoException;
import vic.dominio.Configuracion;
import vic.dominio.TipoDato;
import vic.infraestructura.RepositorioDB;
import vic.infraestructura.Archivos;
import vic.infraestructura.Repositorio;
import vic.infraestructura.RepositorioJSON;
import vic.infraestructura.RepositorioTXT;

public class RepositorioFactory {

    /**
     * tipoArchivo: JSON, TXT o AUTO. Con AUTO el formato se detecta por el CONTENIDO del archivo
     * (si empieza con [ o { es JSON, si no es texto), así que el nombre o la extensión no importan.
     */
    public static Repositorio get(String tipoArchivo, String nombreArchivo) throws ArchivoException {
        String tipo = tipoArchivo == null ? "AUTO" : tipoArchivo.trim().toUpperCase();
        if (tipo.equals("AUTO")) tipo = detectar(nombreArchivo);
        switch (tipo) {
            case "TXT"  -> { return new RepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new RepositorioJSON(nombreArchivo); }
            default -> throw new ArchivoException(
                    "Error al crear el repositorio: tipo de archivo no soportado '" + tipoArchivo + "' (use AUTO, TXT o JSON)");
        }
    }

    /** Repositorio para la base de datos MySQL. */
    public static Repositorio getBD(Configuracion config, TipoDato tipo) {
        return new RepositorioDB(config.getDB_Database(), config.getDB_User(), config.getDB_Password(), tipo);
    }

    /** Devuelve "JSON" o "TXT" según lo que contiene el archivo. */
    public static String detectar(String nombreArchivo) throws ArchivoException {
        String t = Archivos.leerTexto(nombreArchivo).trim();
        return (t.startsWith("[") || t.startsWith("{")) ? "JSON" : "TXT";
    }
}
