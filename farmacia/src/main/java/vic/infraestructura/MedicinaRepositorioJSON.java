package vic.infraestructura;

import vic.dominio.Medicina;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MedicinaRepositorioJSON implements MedicinaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public MedicinaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Medicina> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Medicina> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String laboratorio = campos.get("laboratorio").getAsString();
                double precio = campos.get("precio").getAsDouble();
                int cantidad = campos.get("cantidad").getAsInt();

                lista.add(new Medicina(codigo, nombre, laboratorio, precio, cantidad));
            }
            return lista;
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Error lectura archivo JSON: " + e.getMessage(), e);
        }
    }
}
