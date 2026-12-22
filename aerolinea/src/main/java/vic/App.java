package vic;

import vic.aplicacion.Cargador;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.Resultado;
import vic.aplicacion.SalidaFactory;
import vic.dominio.AerolineaException;
import vic.dominio.ArchivoDeDatos;
import vic.dominio.Configuracion;
import vic.dominio.TipoDato;
import vic.presentacion.Salida;
import vic.presentacion.SelectorSalida;

import java.util.List;

/**
 * Uso (desde la carpeta aerolinea, donde está config.json):
 *   mvn exec:java                                        → lee los archivos de config.json y usa su tipoSalida
 *   mvn exec:java -Dexec.args="consola|log|html|ventana"         → igual, pero con ese medio de salida
 *   mvn exec:java -Dexec.args="preguntar"                → pregunta el medio de salida
 *   mvn exec:java -Dexec.args="<archivo> <tipo>"         → lee SOLO ese archivo (medio según config.json)
 *   mvn exec:java -Dexec.args="<archivo> <tipo> <salida>"
 * <tipo> = aeropuerto | avion | vuelo | pasajero | boleto
 */
public class App {
    public static void main(String[] args) {
        int codigo = ejecutar(args);
        if (codigo != 0) System.exit(codigo);
    }

    static int ejecutar(String[] args) {
        Salida salida = null;
        try {
            Configuracion config = ConfiguracionFactory.get("config.json");

            String medio = args.length == 1 ? args[0] : args.length >= 3 ? args[2] : config.getTipoSalida();
            if (medio.trim().equalsIgnoreCase("PREGUNTAR")) medio = SelectorSalida.preguntar();
            salida = SalidaFactory.get(medio, config);

            if (args.length >= 2) {
                procesar(salida, config, args[0], args[1]);
            } else if (config.usaBD()) {
                for (ArchivoDeDatos a : config.getArchivos())
                    procesar(salida, config, null, a.getTipoDato());
            } else {
                for (ArchivoDeDatos a : config.getArchivos())
                    procesar(salida, config, a.getNombreArchivo(), a.getTipoDato());
            }
            salida.cerrar();
            return 0;
        } catch (AerolineaException e) {
            System.err.println("ERROR: " + e.getMessage());
            if (salida != null) {
                try { salida.cerrar(); } catch (AerolineaException ignorada) { }
            }
            return 1;
        }
    }

    private static void procesar(Salida salida, Configuracion config, String archivo, String tipoTexto) {
        try {
            TipoDato tipo = TipoDato.desde(tipoTexto);
            // archivo == null significa "leer de la base de datos"
            Resultado r = archivo == null
                ? Cargador.cargarBD(config, tipo)
                : Cargador.cargar(config, archivo, tipo);
            salida.mostrar(tipo.getTitulo() + " (" + r.getArchivo() + ", formato " + r.getFormato() + ": "
                + r.getValidos().size() + " válidos, " + r.getErrores().size() + " con error)", r.getValidos());
            for (String error : r.getErrores()) salida.error(error);
        } catch (AerolineaException e) {
            salida.error(e.getMessage());
        }
    }
}
