package vic.presentacion;

import java.util.Scanner;

/** Pregunta al usuario cuál será el medio de salida (consola, log, html o ventana). */
public class SelectorSalida {
    private static final Scanner TECLADO = new Scanner(System.in); // no se cierra: cerraría System.in

    /** Devuelve "CONSOLA", "LOG", "HTML" o "VENTANA". Si no hay teclado disponible, usa CONSOLA. */
    public static String preguntar() {
        while (true) {
            System.out.println("¿Dónde desea ver los resultados?");
            System.out.println("  1) Consola");
            System.out.println("  2) Archivo de log");
            System.out.println("  3) Página HTML");
            System.out.println("  4) Ventana");
            System.out.print("Opción [1]: ");
            if (!TECLADO.hasNextLine()) return "CONSOLA";
            String opcion = TECLADO.nextLine().trim().toLowerCase();
            switch (opcion) {
                case "", "1", "consola" -> { return "CONSOLA"; }
                case "2", "log"         -> { return "LOG"; }
                case "3", "html"        -> { return "HTML"; }
                case "4", "ventana"     -> { return "VENTANA"; }
                default -> System.out.println("Opción no válida: '" + opcion + "'. Intente de nuevo.");
            }
        }
    }
}
