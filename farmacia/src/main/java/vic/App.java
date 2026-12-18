package vic;

import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.aplicacion.MedicinaSalidaFactory;
import vic.dominio.Configuracion;
import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.presentacion.MedicinaSalida;

import java.util.List;

public class App {
    public static void main(String[] args) {
        // Opcional: java vic.App otra-config.json
        String rutaConfig = args.length > 0 ? args[0] : "config.json";
        try {
            Configuracion config = ConfiguracionFactory.get(rutaConfig);

            MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                    config.getTipoArchivo(),
                    config.getNombreArchivo());
            List<Medicina> lista = repo.getAll();

            MedicinaSalida salida = MedicinaSalidaFactory.get(config);
            salida.show(lista);

            if (config.getTipoSalida().trim().equalsIgnoreCase("HTML")) {
                System.out.println(lista.size() + " medicinas escritas en " + config.getNombreArchivoHTML());
            }
        } catch (RuntimeException e) {
            System.err.println("ERROR: " + e.getMessage());
            System.exit(1);
        }
    }
}
