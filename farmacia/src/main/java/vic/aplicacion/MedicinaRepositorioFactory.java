package vic.aplicacion;

import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioTXT;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo.equalsIgnoreCase("TXT")) {
            return new MedicinaRepositorioTXT(nombreArchivo);
        } else if (tipoArchivo.equalsIgnoreCase("JSON")) {
            return new MedicinaRepositorioJSON(nombreArchivo);
        }
        throw new IllegalArgumentException("Tipo de archivo no soportado: " + tipoArchivo);
    }
}
