package vic.presentacion;

import vic.dominio.Medicina;
import vic.infraestructura.Archivos;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class MedicinaHTML implements MedicinaSalida {
    private static final String MARCA = "<ListaMedicinas>";

    // Atributos (vienen de config.json)
    private final String nombrePlantilla;
    private final String nombreArchivoSalida;

    // Constructor
    public MedicinaHTML(String nombrePlantilla, String nombreArchivoSalida) {
        this.nombrePlantilla = nombrePlantilla;
        this.nombreArchivoSalida = nombreArchivoSalida;
    }

    @Override
    public void show(List<Medicina> lista) {
        StringBuilder tabla = new StringBuilder();
        tabla.append("<table>\n");
        tabla.append("  <tr><th>#</th><th>Código</th><th>Nombre</th><th>Laboratorio</th>")
             .append("<th>Cantidad</th><th>Precio</th></tr>\n");
        int contador = 0;
        for (Medicina medicina : lista) {
            contador++;
            tabla.append("  <tr>")
                 .append("<td>").append(contador).append("</td>")
                 .append("<td>").append(escapar(medicina.getCodigo())).append("</td>")
                 .append("<td>").append(escapar(medicina.getNombre())).append("</td>")
                 .append("<td>").append(escapar(medicina.getLaboratorio())).append("</td>")
                 .append("<td class=\"num\">").append(medicina.getCantidad()).append("</td>")
                 .append("<td class=\"num\">")
                 .append(String.format(Locale.US, "%.2f", medicina.getPrecio())).append("</td>")
                 .append("</tr>\n");
        }
        tabla.append("</table>");

        try {
            String plantilla = Archivos.leerTexto(nombrePlantilla);
            if (!plantilla.contains(MARCA)) {
                throw new IllegalArgumentException("la plantilla no contiene la marca " + MARCA);
            }
            plantilla = plantilla.replace(MARCA, tabla.toString());
            Files.writeString(Path.of(nombreArchivoSalida), plantilla, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar archivos de salida HTML: " + e.getMessage(), e);
        }
    }

    private static String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
