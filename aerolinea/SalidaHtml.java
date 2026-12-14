import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/** Salida a una página HTML que se abre con el navegador. */
public class SalidaHtml implements Salida {
    private final String ruta;
    private final StringBuilder cuerpo = new StringBuilder();

    public SalidaHtml(String ruta) { this.ruta = ruta; }

    @Override
    public void mostrar(String titulo, List<?> elementos) {
        cuerpo.append("<h2>").append(escapar(titulo)).append("</h2>\n<ul>\n");
        for (Object o : elementos) cuerpo.append("  <li>").append(escapar(String.valueOf(o))).append("</li>\n");
        cuerpo.append("</ul>\n");
    }

    @Override
    public void error(String mensaje) {
        cuerpo.append("<p class=\"error\">").append(escapar(mensaje)).append("</p>\n");
    }

    @Override
    public void cerrar() {
        String html = "<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n<meta charset=\"UTF-8\">\n"
            + "<title>Aerolínea</title>\n<style>\n"
            + "body{font-family:Arial,sans-serif;margin:2rem;} h2{color:#1a4f8b;}\n"
            + "li{font-family:Consolas,monospace;margin:2px 0;} .error{color:#b00020;font-weight:bold;}\n"
            + "</style>\n</head>\n<body>\n<h1>Aerolínea</h1>\n" + cuerpo + "</body>\n</html>\n";
        try {
            Files.write(Paths.get(ruta), html.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.err.println("No se pudo escribir el HTML '" + ruta + "': " + e.getMessage());
        }
    }

    private static String escapar(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
