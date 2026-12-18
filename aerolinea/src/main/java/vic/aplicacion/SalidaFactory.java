package vic.aplicacion;

import vic.dominio.AerolineaException;
import vic.dominio.ArchivoException;
import vic.dominio.Configuracion;
import vic.presentacion.Salida;
import vic.presentacion.SalidaConsola;
import vic.presentacion.SalidaHtml;
import vic.presentacion.SalidaLog;

public class SalidaFactory {

    /** medio: consola | log | html (o 1 | 2 | 3). */
    public static Salida get(String medio, Configuracion config) throws AerolineaException {
        switch (medio == null ? "" : medio.trim().toUpperCase()) {
            case "1", "CONSOLA" -> { return new SalidaConsola(); }
            case "2", "LOG"     -> { return new SalidaLog(config.getNombreArchivoLog()); }
            case "3", "HTML"    -> { return new SalidaHtml(config.getNombrePlantillaHTML(), config.getNombreArchivoHTML()); }
            default -> throw new AerolineaException(
                    "Medio de salida no soportado '" + medio + "' (use consola, log o html)");
        }
    }
}
