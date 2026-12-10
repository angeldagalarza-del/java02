import java.util.Map;

public class Pasajero {
    private String cedula;
    private String nombre;
    private String apellido;
    private String nacionalidad;
    private String telefono;

    public Pasajero(String cedula, String nombre, String apellido, String nacionalidad, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacionalidad = nacionalidad;
        this.telefono = telefono;
    }

    public static Pasajero desdeMapa(Map<String, String> m) {
        return new Pasajero(
            m.get("cedula"), m.get("nombre"), m.get("apellido"), m.get("nacionalidad"), m.get("telefono"));
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNacionalidad() { return nacionalidad; }
    public String getTelefono() { return telefono; }

    @Override
    public String toString() {
        return "Pasajero{cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + ", nacionalidad=" + nacionalidad + ", telefono=" + telefono + "}";
    }
}
