import java.util.List;

/** Salida por pantalla. Es la ÚNICA clase (junto al selector) que usa System.out. */
public class SalidaConsola implements Salida {
    @Override
    public void mostrar(String titulo, List<?> elementos) {
        System.out.println("=== " + titulo + " ===");
        for (Object o : elementos) System.out.println(o);
    }

    @Override
    public void error(String mensaje) { System.out.println("[ERROR] " + mensaje); }

    @Override
    public void cerrar() { }
}
