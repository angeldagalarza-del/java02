package vic.aplicacion;

import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioTXT;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(String tipoArchivo, String nombreArchivo) {
        switch (tipoArchivo.trim().toUpperCase()) {
            case "TXT"  -> { return new MedicinaRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new MedicinaRepositorioJSON(nombreArchivo); }
            default -> throw new RuntimeException(
                    "Error al crear el repositorio: tipo de archivo no soportado '" + tipoArchivo + "' (use TXT o JSON)");
        }
    }
}
