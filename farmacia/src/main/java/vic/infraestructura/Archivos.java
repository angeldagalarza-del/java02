package vic.infraestructura;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Lectura de archivos de texto en UTF-8 (quita la marca BOM que agrega el Bloc de notas de Windows). */
public final class Archivos {
    private Archivos() { }

    public static String leerTexto(String nombreArchivo) throws IOException {
        String texto = Files.readString(Path.of(nombreArchivo), StandardCharsets.UTF_8);
        if (texto.startsWith("\uFEFF")) {
            texto = texto.substring(1);
        }
        return texto;
    }
}
