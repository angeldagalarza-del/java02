import java.util.Scanner;

/** Pregunta (o recibe como argumento) cuál será el medio de salida y devuelve el objeto Salida correspondiente. */
public class SelectorSalida {
    public static Salida elegir(String preferida) {
        String opcion = preferida;
        if (opcion == null) {
            System.out.println("¿Dónde desea ver los resultados?");
            System.out.println("  1) Consola");
            System.out.println("  2) Archivo de log (salida.log)");
            System.out.println("  3) Página HTML (salida.html)");
            System.out.print("Opción [1]: ");
            Scanner teclado = new Scanner(System.in); // no se cierra: cerraría System.in
            opcion = teclado.hasNextLine() ? teclado.nextLine() : "1";
        }
        switch (opcion.trim().toLowerCase()) {
            case "2": case "log":
                System.out.println("Los resultados se guardarán en salida.log");
                return new SalidaLog("salida.log");
            case "3": case "html":
                System.out.println("Los resultados se guardarán en salida.html");
                return new SalidaHtml("salida.html");
            default:
                return new SalidaConsola();
        }
    }
}
