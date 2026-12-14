import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

/** Coordina todo: lee el archivo, detecta su formato, lo parsea, valida cada registro y crea los objetos. */
public class Cargador {
    public static Resultado cargar(String archivo, TipoDato tipo) throws ArchivoException {
        String contenido = leerArchivo(archivo);
        Formato formato = Formato.detectar(contenido);
        List<Map<String, String>> registros = formato.getLector().parsear(contenido);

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

    private static String leerArchivo(String archivo) throws ArchivoException {
        if (archivo == null || archivo.trim().isEmpty())
            throw new ArchivoException("No se indicó el nombre del archivo.");
        try {
            String texto = new String(Files.readAllBytes(Paths.get(archivo)), StandardCharsets.UTF_8);
            if (texto.startsWith("\uFEFF")) texto = texto.substring(1); // quita la marca BOM de Windows
            if (texto.trim().isEmpty()) throw new ArchivoException("El archivo '" + archivo + "' está vacío.");
            return texto;
        } catch (NoSuchFileException e) {
            throw new ArchivoException("No se encontró el archivo '" + archivo
                + "'. Revise el nombre y la carpeta desde la que ejecuta el programa.", e);
        } catch (IOException e) {
            throw new ArchivoException("No se pudo leer el archivo '" + archivo + "': " + e.getMessage(), e);
        }
    }

    private static void limpiar(Map<String, String> registro) {
        for (Map.Entry<String, String> e : registro.entrySet())
            if (e.getValue() != null) e.setValue(e.getValue().trim());
    }
}
