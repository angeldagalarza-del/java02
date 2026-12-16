package vic.dominio;

public class Medicina {
    // Definición de atributos
    private String codigo;
    private String nombre;
    private String laboratorio;
    private double precio;
    private int cantidad;

    // Método constructor
    public Medicina(String codigo, String nombre, String laboratorio, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos para acceder a los atributos
    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }

    public double getPrecio() {
        return this.precio;
    }

    public int getCantidad() {
        return this.cantidad;
    }
}
