package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.presentacion.MedicinaConsola;
import vic.presentacion.MedicinaHTML;
import vic.presentacion.MedicinaSalida;

public class MedicinaSalidaFactory {

    public static MedicinaSalida get(Configuracion config) {
        switch (config.getTipoSalida().trim().toUpperCase()) {
            case "HTML"    -> { return new MedicinaHTML(config.getNombrePlantillaHTML(), config.getNombreArchivoHTML()); }
            case "CONSOLA" -> { return new MedicinaConsola(); }
            default -> throw new RuntimeException(
                    "Error al crear la salida: tipo no soportado '" + config.getTipoSalida() + "' (use HTML o CONSOLA)");
        }
    }
}
