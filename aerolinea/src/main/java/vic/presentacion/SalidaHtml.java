package vic.presentacion;

import vic.dominio.ArchivoException;
import vic.dominio.Registro;
import vic.infraestructura.Archivos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/** Salida a una página HTML: toma una plantilla y reemplaza la marca <ListaAerolinea> por las tablas. */
public class SalidaHtml implements Salida {
    private static final String MARCA = "<ListaAerolinea>";

    private final String plantilla;
    private final String rutaSalida;
    private final StringBuilder cuerpo = new StringBuilder();

    public SalidaHtml(String nombrePlantilla, String rutaSalida) throws ArchivoException {
        this.plantilla = Archivos.leerTexto(nombrePlantilla);
        if (!plantilla.contains(MARCA))
            throw new ArchivoException("La plantilla '" + nombrePlantilla + "' no contiene la marca " + MARCA);
        this.rutaSalida = rutaSalida;
    }

    @Override
    public void mostrar(String titulo, List<? extends Registro> elementos) {
        cuerpo.append("<h2>").append(escapar(titulo)).append("</h2>\n");
        if (elementos.isEmpty()) {
            cuerpo.append("<p>(sin registros válidos)</p>\n");
            return;
        }
        cuerpo.append("<table>\n  <tr>");
        for (String campo : elementos.get(0).aMapa().keySet())
            cuerpo.append("<th>").append(escapar(campo)).append("</th>");
        cuerpo.append("</tr>\n");
        for (Registro r : elementos) {
            cuerpo.append("  <tr>");
            for (Map.Entry<String, String> c : r.aMapa().entrySet())
                cuerpo.append("<td>").append(escapar(c.getValue())).append("</td>");
            cuerpo.append("</tr>\n");
        }
        cuerpo.append("</table>\n");
    }

    @Override
    public void error(String mensaje) {
        cuerpo.append("<p class=\"error\">").append(escapar(mensaje)).append("</p>\n");
    }

    @Override
    public void cerrar() throws ArchivoException {
        try {
            Files.writeString(Path.of(rutaSalida), plantilla.replace(MARCA, cuerpo.toString()), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ArchivoException("No se pudo escribir el HTML '" + rutaSalida + "': " + e.getMessage(), e);
        }
    }

    private static String escapar(String s) {
        return String.valueOf(s).replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
