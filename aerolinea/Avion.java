import java.util.Map;

public class Avion {
    private String matricula;
    private String modelo;
    private String fabricante;
    private int capacidad;

    public Avion(String matricula, String modelo, String fabricante, int capacidad) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.capacidad = capacidad;
    }

    public static Avion desdeMapa(Map<String, String> m) {
        return new Avion(
            m.get("matricula"), m.get("modelo"), m.get("fabricante"), Integer.parseInt(m.get("capacidad")));
    }

    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public String getFabricante() { return fabricante; }
    public int getCapacidad() { return capacidad; }

    @Override
    public String toString() {
        return "Avion{matricula=" + matricula + ", modelo=" + modelo + ", fabricante=" + fabricante + ", capacidad=" + capacidad + "}";
    }
}
