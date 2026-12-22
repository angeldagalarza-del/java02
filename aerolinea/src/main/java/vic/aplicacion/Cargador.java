package vic.aplicacion;

import vic.dominio.ArchivoException;
import vic.dominio.Configuracion;
import vic.dominio.DatoInvalidoException;
import vic.dominio.TipoDato;
import vic.infraestructura.Repositorio;

import java.util.List;
import java.util.Map;

/** Coordina todo: crea el repositorio, lee el archivo, valida cada registro y crea los objetos. */
public class Cargador {
    public static Resultado cargar(Configuracion config, String archivo, TipoDato tipo) throws ArchivoException {
        // Si la configuración dice BD pero se pide un archivo, el formato se detecta solo
        String formato = config.getTipoArchivo().equalsIgnoreCase("AUTO") || config.usaBD()
                ? RepositorioFactory.detectar(archivo)
                : config.getTipoArchivo().toUpperCase();
        Repositorio repo = RepositorioFactory.get(formato, archivo);
        return validar(repo.getAll(), archivo, tipo, formato);
    }

    /** Igual que cargar, pero leyendo la tabla de MySQL que corresponde al tipo de dato. */
    public static Resultado cargarBD(Configuracion config, TipoDato tipo) throws ArchivoException {
        Repositorio repo = RepositorioFactory.getBD(config, tipo);
        return validar(repo.getAll(), "tabla " + tipo.getTitulo().toLowerCase(), tipo, "BD");
    }

    private static Resultado validar(List<Map<String, String>> registros, String archivo,
                                     TipoDato tipo, String formato) {
        Resultado resultado = new Resultado(archivo, tipo, formato);
        int numero = 0;
        for (Map<String, String> registro : registros) {
            numero++;
            try {
                limpiar(registro);
                Validador.validar(tipo, registro, numero);
                resultado.agregarValido(tipo.crear(registro));
            } catch (DatoInvalidoException e) {
                resultado.agregarError(archivo + " → " + e.getMessage());
            }
        }
        return resultado;
    }

    private static void limpiar(Map<String, String> registro) {
        for (Map.Entry<String, String> e : registro.entrySet())
            if (e.getValue() != null) e.setValue(e.getValue().trim());
    }
}
