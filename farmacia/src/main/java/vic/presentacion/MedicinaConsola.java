package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import java.util.Locale;

public class MedicinaConsola implements MedicinaSalida {
    // Métodos
    @Override
    public void show(List<Medicina> lista) {
        int contador = 0;
        for (Medicina medicina : lista) {
            contador++;
            System.out.println(" " + contador + " - " +
                    medicina.getCodigo() + ": " +
                    medicina.getNombre() + " " +
                    medicina.getLaboratorio() + " " +
                    medicina.getCantidad() + " " +
                    String.format(Locale.US, "%.2f", medicina.getPrecio()));
        }
    }
}
