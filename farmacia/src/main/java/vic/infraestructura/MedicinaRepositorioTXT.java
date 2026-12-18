package vic.infraestructura;

import vic.dominio.Medicina;

import java.io.IOException;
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
            String[] datos = Archivos.leerTexto(nombreArchivo).split("\\r?\\n");
            List<Medicina> lista = new ArrayList<>();

            int numero = 0;
            for (String linea : datos) {
                numero++;
                if (linea.isBlank()) {
                    continue; // ignora líneas vacías
                }
                // Formato: codigo;nombre;laboratorio;precio;cantidad
                String[] campos = linea.split(";");
                if (campos.length < 5) {
                    throw new IllegalArgumentException("línea " + numero
                            + ": se esperaban 5 campos separados por ';' y hay " + campos.length);
                }

                String codigo = campos[0].trim();
                String nombre = campos[1].trim();
                String laboratorio = campos[2].trim();
                double precio = Double.parseDouble(campos[3].trim());
                int cantidad = Integer.parseInt(campos[4].trim());

                lista.add(new Medicina(codigo, nombre, laboratorio, precio, cantidad));
            }
            return lista;
        } catch (IOException | RuntimeException e) {
            throw new RuntimeException("Error lectura archivo TXT '" + nombreArchivo + "': " + e.getMessage(), e);
        }
    }
}
