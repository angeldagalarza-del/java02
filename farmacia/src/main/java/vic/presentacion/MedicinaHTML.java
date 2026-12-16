package vic.presentacion;

import vic.dominio.Medicina;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class MedicinaHTML implements MedicinaSalida {
    // Atributos
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    // Constructor
    public MedicinaHTML(String nombreArchivoHTML, String nombrePlantillaHTML) {
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

    @Override
    public void show(List<Medicina> lista) {
        StringBuilder tabla = new StringBuilder();
        tabla.append("<table border=\"1\">\n");
        tabla.append("<tr><th>Código</th><th>Nombre</th><th>Laboratorio</th>")
             .append("<th>Cantidad</th><th>Precio</th></tr>\n");
        for (Medicina medicina : lista) {
            tabla.append("<tr>")
                 .append("<td>").append(escapar(medicina.getCodigo())).append("</td>")
                 .append("<td>").append(escapar(medicina.getNombre())).append("</td>")
                 .append("<td>").append(escapar(medicina.getLaboratorio())).append("</td>")
                 .append("<td>").append(medicina.getCantidad()).append("</td>")
                 .append("<td>").append(String.format(Locale.US, "%.2f", medicina.getPrecio())).append("</td>")
                 .append("</tr>\n");
        }
        tabla.append("</table>");

        try {
            String plantilla = Files.readString(Path.of(nombrePlantillaHTML), StandardCharsets.UTF_8);
            plantilla = plantilla.replace("<ListaMedicinas>", tabla.toString());
            Files.writeString(Path.of(nombreArchivoHTML), plantilla, StandardCharsets.UTF_8);
            System.out.println("Archivo generado: " + nombreArchivoHTML);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar archivo de salida HTML: " + e.getMessage(), e);
        }
    }

    private static String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
