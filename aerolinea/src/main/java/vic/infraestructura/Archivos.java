package vic.infraestructura;

import vic.dominio.ArchivoException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

/** Lectura de archivos de texto en UTF-8 con mensajes de error claros. */
public final class Archivos {
    private Archivos() { }

    public static String leerTexto(String nombreArchivo) throws ArchivoException {
        if (nombreArchivo == null || nombreArchivo.trim().isEmpty())
            throw new ArchivoException("No se indicó el nombre del archivo.");
        try {
            String texto = Files.readString(Path.of(nombreArchivo), StandardCharsets.UTF_8);
            if (texto.startsWith("\uFEFF")) texto = texto.substring(1); // quita la marca BOM de Windows
            if (texto.trim().isEmpty())
                throw new ArchivoException("El archivo '" + nombreArchivo + "' está vacío.");
            return texto;
        } catch (NoSuchFileException e) {
            throw new ArchivoException("No se encontró el archivo '" + nombreArchivo
                + "'. Revise el nombre y la carpeta desde la que ejecuta el programa.", e);
        } catch (IOException e) {
            throw new ArchivoException("No se pudo leer el archivo '" + nombreArchivo + "': " + e.getMessage(), e);
        }
    }
}
