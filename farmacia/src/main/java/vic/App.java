package vic;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioTXT;
import vic.presentacion.MedicinaConsola;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            MedicinaRepositorio repo;
            if (tipoArchivo.equalsIgnoreCase("TXT")) {          // Caso 1: archivo TXT
                repo = new MedicinaRepositorioTXT(nombreArchivo);
            } else if (tipoArchivo.equalsIgnoreCase("JSON")) {  // Caso 2: archivo JSON
                repo = new MedicinaRepositorioJSON(nombreArchivo);
            } else {
                System.out.println("Error: Tipo de archivo no soportado. Usa JSON o TXT.");
                return;
            }

            List<Medicina> lista = repo.getAll();

            MedicinaConsola consola = new MedicinaConsola();
            consola.show(lista);

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}
