package vic.infraestructura;

import vic.dominio.Medicina;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MedicinaRepositorioTXT implements MedicinaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public MedicinaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Medicina> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Medicina> lista = new ArrayList<>();

            for (String linea : datos) {
                if (linea.isBlank()) {
                    continue; // ignora líneas vacías
                }
                // Formato: codigo;nombre;laboratorio;precio;cantidad
                String[] campos = linea.split(";");

                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String laboratorio = campos[2].trim();
                double precio = Double.parseDouble(campos[3].trim());
                int cantidad = Integer.parseInt(campos[4].trim());

                lista.add(new Medicina(codigo, nombre, laboratorio, precio, cantidad));
            }
            return lista;
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Error lectura archivo TXT: " + e.getMessage(), e);
        }
    }
}
