import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.gson.*;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            // Caso 1: Archivo TXT
            if (tipoArchivo.equalsIgnoreCase("TXT")) {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
                int contador = 0;

                for (String linea : datos) 
           {
                    contador++;
                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];
                    String cantidad = campos[3];
                    String precio = campos[4];

                    // Verifica que el orden (precio, cantidad) coincida con tu clase Medicina
                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);

                    System.out.println(" " + contador + " - " +
                                       medicina.getCodigo() + ": " +
                                       medicina.getNombre() + " " +
                                       medicina.getLaboratorio() + " " +
                                       medicina.getCantidad() + " " +
                                       medicina.getPrecio());
		
                }

            // Caso 2: Archivo JSON
            } else if (tipoArchivo.equalsIgnoreCase("JSON")) {
                String contenido = Files.readString(Path.of(nombreArchivo));
                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
		
		int contador = 0;
                for (JsonElement fila : datos) {
                    JsonObject campos = fila.getAsJsonObject();
                    System.out.println("- " + campos.get("codigo").getAsString());
			

			campos.get("codigo").getAsString();
			campos.get("nombre").getAsString();
			campos.get("laboratorio").getAsString();
			campos.get("precio").getAsDouble();
			campos.get("cantidad").getAsInt();

                }

                System.out.println("pendiente de implementacion");
            } else {
                System.out.println("Error: Tipo de archivo no soportado. Usa JSON o TXT.");
            }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}
