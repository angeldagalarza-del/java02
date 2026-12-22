package vic.infraestructura;

import vic.dominio.ArchivoException;
import vic.dominio.TipoDato;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lee una tabla de MySQL y devuelve sus filas igual que los repositorios JSON y TXT. */
public class RepositorioDB implements Repositorio {
    // Atributos
    private final String url;
    private final String usuario;
    private final String clave;
    private final TipoDato tipo;

    // Constructor
    public RepositorioDB(String url, String usuario, String clave, TipoDato tipo) {
        this.url = url;
        this.usuario = usuario;
        this.clave = clave;
        this.tipo = tipo;
    }

    // Métodos
    @Override
    public List<Map<String, String>> getAll() throws ArchivoException {
        // La tabla se llama como el título (aeropuertos, aviones...) y las columnas como los campos.
        String tabla = tipo.getTitulo().toLowerCase();
        String columnas = String.join(", ", tipo.getEsquema().keySet());
        String sql = "SELECT " + columnas + " FROM " + tabla;

        // try-with-resources: cierra la conexión, la sentencia y el resultado automáticamente
        try (Connection conn = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement stm = conn.prepareStatement(sql);
             ResultSet res = stm.executeQuery()) {

            List<Map<String, String>> lista = new ArrayList<>();
            while (res.next()) {
                Map<String, String> registro = new LinkedHashMap<>();
                for (String campo : tipo.getEsquema().keySet()) {
                    String valor = res.getString(campo);
                    registro.put(campo, valor == null ? "" : valor);
                }
                lista.add(registro);
            }
            return lista;
        } catch (SQLException e) {
            throw new ArchivoException("Error al consultar la tabla '" + tabla + "': " + e.getMessage(), e);
        }
    }
}
