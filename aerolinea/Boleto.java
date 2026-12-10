import java.util.Map;

public class Boleto {
    private String codigo;
    private String cedula;
    private String vuelo;
    private String asiento;
    private double precio;

    public Boleto(String codigo, String cedula, String vuelo, String asiento, double precio) {
        this.codigo = codigo;
        this.cedula = cedula;
        this.vuelo = vuelo;
        this.asiento = asiento;
        this.precio = precio;
    }

    public static Boleto desdeMapa(Map<String, String> m) {
        return new Boleto(
            m.get("codigo"), m.get("cedula"), m.get("vuelo"), m.get("asiento"), Double.parseDouble(m.get("precio")));
    }

    public String getCodigo() { return codigo; }
    public String getCedula() { return cedula; }
    public String getVuelo() { return vuelo; }
    public String getAsiento() { return asiento; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Boleto{codigo=" + codigo + ", cedula=" + cedula + ", vuelo=" + vuelo + ", asiento=" + asiento + ", precio=" + precio + "}";
    }
}
