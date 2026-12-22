package vic;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.infraestructura.MedicinaRepositorio;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.presentacion.MedicinaSalida;
import vic.aplicacion.MedicinaSalidaFactory;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion();
        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);
        List<Medicina> lista = repo.getAll();
        MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());
        salida.show(lista);
    }
}
