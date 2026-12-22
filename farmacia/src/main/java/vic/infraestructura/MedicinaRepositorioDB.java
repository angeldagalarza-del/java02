<<<<<<< HEAD
package vic.infraestructura;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class MedicinaRepositorioDB implements MedicinaRepositorio{
  // Atributos
  private String DB_Database;
  private String DB_User;
  private String DB_Password;
  private String sqlConsult = "select codigo,nombre,laboratorio, precio, cantidad from medicinas;";
  // Constructores
  public MedicinaRepositorioDB (String DB_Database, String DB_User, String DB_Password){
    this.DB_Database = DB_Database;
    this.DB_User = DB_User;
    this.DB_Password = DB_Password;
  }
  // Métodos
  @Override
  public List<Medicina> getAll(){
    try{
      Connection conn = DriverManager.getConnection(DB_Database, DB_User,DB_Password);
      Stament stm = conngetSatment(this.sqlConsulta);
      ResultSet res = stm executeQuery();
      while (res.next()){
	Medicinas medicinas = new Medicinas(
            res.getString("codigo"),
            res.getString("nombre"),
            res.getString("laboratorio")
        );
        lista.add(medicina);
    }
} catch (Exception e){
    String mensaje = "Error al consultar la base de datos";
    throw new RuntimeException(mensaje, e);
    }
    List<Medicina> lista = new ArrayList<>();
    return lista;
  }
}

=======
package vic.infraestructura;

import vic.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class MedicinaRepositorioDB implements MedicinaRepositorio {
    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;
    private String sqlConsulta = "SELECT codigo, nombre, laboratorio, precio, cantidad FROM medicinas";
    private String sqlConsultaPorCodigo = "SELECT 1 FROM medicinas WHERE codigo = ?";
    private String sqlInsert = "insert into medicina values (?,?,?,?,?,?);";
    private String sqlUpdate = "update medicina " +
                               " set nombre = ? , laboratorio = ?, precio = ? , stock = ?, fechavencimiento = ? " +
                               " where codigo = ?;";

    // Constructores
    public MedicinaRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos
    @Override
    public List<Medicina> getAll() {
        List<Medicina> lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
             Statement stm = conn.createStatement();
             ResultSet res = stm.executeQuery(this.sqlConsulta)) {

            while (res.next()) {
                Medicina medicina = new Medicina(
                    res.getString("codigo"),
                    res.getString("nombre"),
                    res.getString("laboratorio"),
                    res.getDouble("precio"),
                    res.getInt("cantidad")
                );
                lista.add(medicina);
            }
        } catch (Exception e) {
            String mensaje = "Error al consultar la base de datos";
            throw new RuntimeException(mensaje, e);
        }
        return lista;
    }

    // Consultar si existe una medicina en la DB
    public boolean existe(String codigo) {
        try (Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
             PreparedStatement stm = conn.prepareStatement(this.sqlConsultaPorCodigo)) {

            stm.setString(1, codigo);
            try (ResultSet res = stm.executeQuery()) {
                return res.next();
            }
        } catch (Exception e) {
            String mensaje = "Error al verificar si existe una medicina en la BD";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Grabar un medicamento en la BD
    public boolean grabar(Medicina medicina) {
        try (Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
             PreparedStatement stm = conn.prepareStatement(sqlInsert)) {

            stm.setString(1, medicina.getCodigo());
            stm.setString(2, medicina.getNombre());
            stm.setString(3, medicina.getLaboratorio());
            stm.setDouble(4, medicina.getPrecio());
            stm.setInt(5, medicina.getCantidad());
            // Recuerda descomentar y ajustar el 6to parámetro antes de ejecutar:
            // stm.setString(6, medicina.getFechaVencimiento());

            int filasAfectadas = stm.executeUpdate();
            return filasAfectadas > 0;

        } catch (Exception e) {
            String mensaje = "Error al grabar una nueva medicina en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }
} // <--- Esta es la llave que cierra la clase
>>>>>>> 4d0db1e (arreglos de ventana)
