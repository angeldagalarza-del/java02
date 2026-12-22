package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioTXT;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioDB;

public class MedicinaRepositorioFactory {
    public static MedicinaRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> {
                return new MedicinaRepositorioTXT(config.getNombreArchivo());
            }
            case "JSON" -> {
                return new MedicinaRepositorioJSON(config.getNombreArchivo());
            }
            case "BD", "MYSQL" -> {
                return new MedicinaRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }
            default -> {
                throw new RuntimeException("El tipo de entrada no está contemplado");
            }
        }
    }
}
