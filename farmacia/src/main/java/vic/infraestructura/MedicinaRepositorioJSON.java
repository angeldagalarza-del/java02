package vic.infraestructura;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import vic.dominio.Medicina;

import java.io.IOException;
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
            String contenido = Archivos.leerTexto(nombreArchivo);
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Medicina> lista = new ArrayList<>();

            int numero = 0;
            for (JsonElement fila : datos) {
                numero++;
                JsonObject campos = fila.getAsJsonObject();

                String codigo = leer(campos, "codigo", numero).getAsString();
                String nombre = leer(campos, "nombre", numero).getAsString();
                String laboratorio = leer(campos, "laboratorio", numero).getAsString();
                double precio = leer(campos, "precio", numero).getAsDouble();
                int cantidad = leer(campos, "cantidad", numero).getAsInt();

                lista.add(new Medicina(codigo, nombre, laboratorio, precio, cantidad));
            }
            return lista;
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Error lectura archivo JSON '" + nombreArchivo + "': " + e.getMessage(), e);
        }
    }

    private JsonElement leer(JsonObject campos, String clave, int numero) {
        JsonElement valor = campos.get(clave);
        if (valor == null || valor.isJsonNull()) {
            throw new IllegalArgumentException("registro " + numero + ": falta el campo '" + clave + "'");
        }
        return valor;
    }
}
