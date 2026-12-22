package vic.aplicacion;

import vic.dominio.AerolineaException;
import vic.dominio.ArchivoException;
import vic.dominio.Configuracion;
import vic.presentacion.Salida;
import vic.presentacion.SalidaConsola;
import vic.presentacion.SalidaHtml;
import vic.presentacion.SalidaLog;
import vic.presentacion.SalidaVentana;

public class SalidaFactory {

    /** medio: consola | log | html | ventana (o 1 | 2 | 3 | 4). */
    public static Salida get(String medio, Configuracion config) throws AerolineaException {
        switch (medio == null ? "" : medio.trim().toUpperCase()) {
            case "1", "CONSOLA" -> { return new SalidaConsola(); }
            case "2", "LOG"     -> { return new SalidaLog(config.getNombreArchivoLog()); }
            case "3", "HTML"    -> { return new SalidaHtml(config.getNombrePlantillaHTML(), config.getNombreArchivoHTML()); }
            case "4", "VENTANA" -> { return new SalidaVentana("Aerolínea", 900, 600); }
            default -> throw new AerolineaException(
                    "Medio de salida no soportado '" + medio + "' (use consola, log, html o ventana)");
        }
    }
}
