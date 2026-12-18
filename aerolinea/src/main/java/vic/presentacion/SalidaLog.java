package vic.presentacion;

import vic.dominio.ArchivoException;
import vic.dominio.Registro;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Salida a un archivo de log: cada línea lleva fecha y hora. */
public class SalidaLog implements Salida {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String ruta;
    private final List<String> lineas = new ArrayList<>();

    public SalidaLog(String ruta) { this.ruta = ruta; }

    private void anotar(String nivel, String texto) {
        lineas.add(LocalDateTime.now().format(FORMATO) + " [" + nivel + "] " + texto);
    }

    @Override
    public void mostrar(String titulo, List<? extends Registro> elementos) {
        anotar("INFO", "=== " + titulo + " ===");
        for (Registro r : elementos) anotar("INFO", String.valueOf(r));
    }

    @Override
    public void error(String mensaje) { anotar("ERROR", mensaje); }

    @Override
    public void cerrar() throws ArchivoException {
        try {
            Files.write(Path.of(ruta), lineas, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new ArchivoException("No se pudo escribir el log '" + ruta + "': " + e.getMessage(), e);
        }
    }
}
