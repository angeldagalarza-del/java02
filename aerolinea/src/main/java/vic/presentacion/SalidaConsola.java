package vic.presentacion;

import vic.dominio.Registro;

import java.util.List;

/** Salida por pantalla. Es la ÚNICA clase de salida (junto al selector y la App) que usa System.out. */
public class SalidaConsola implements Salida {
    @Override
    public void mostrar(String titulo, List<? extends Registro> elementos) {
        System.out.println("=== " + titulo + " ===");
        for (Registro r : elementos) System.out.println(r);
    }

    @Override
    public void error(String mensaje) { System.out.println("[ERROR] " + mensaje); }

    @Override
    public void cerrar() { }
}
