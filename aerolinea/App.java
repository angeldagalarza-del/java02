/**
 * Uso:
 *   java App                          → pregunta el medio de salida y lee los 5 archivos por defecto
 *   java App consola|log|html         → igual, sin preguntar
 *   java App <archivo> <tipo>         → lee SOLO ese archivo (pregunta el medio de salida)
 *   java App <archivo> <tipo> <salida>
 * <tipo> = aeropuerto | avion | vuelo | pasajero | boleto
 */
public class App {
    private static final String[][] POR_DEFECTO = {
        {"aeropuertos.json", "aeropuerto"}, {"aviones.json", "avion"}, {"vuelos.json", "vuelo"},
        {"pasajeros.json", "pasajero"}, {"boletos.json", "boleto"}
    };

    public static void main(String[] args) {
        String medio = args.length == 1 ? args[0] : args.length >= 3 ? args[2] : null;
        Salida salida = SelectorSalida.elegir(medio);
        try {
            if (args.length >= 2) {
                procesar(salida, args[0], args[1]);
            } else {
                for (String[] par : POR_DEFECTO) procesar(salida, par[0], par[1]);
            }
        } finally {
            salida.cerrar();
        }
    }

    private static void procesar(Salida salida, String archivo, String tipoTexto) {
        try {
            TipoDato tipo = TipoDato.desde(tipoTexto);
            Resultado r = Cargador.cargar(archivo, tipo);
            salida.mostrar(tipo.getTitulo() + " (" + archivo + ", formato " + r.getFormato() + ": "
                + r.getValidos().size() + " válidos, " + r.getErrores().size() + " con error)", r.getValidos());
            for (String error : r.getErrores()) salida.error(error);
        } catch (AerolineaException e) {
            salida.error(e.getMessage());
        }
    }
}
