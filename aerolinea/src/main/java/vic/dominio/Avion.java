package vic.dominio;

import java.util.LinkedHashMap;
import java.util.Map;

public class Avion implements Registro {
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
        return new Avion(m.get("matricula"), m.get("modelo"), m.get("fabricante"),
            Integer.parseInt(m.get("capacidad")));
    }

    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public String getFabricante() { return fabricante; }
    public int getCapacidad() { return capacidad; }

    @Override
    public Map<String, String> aMapa() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("matricula", matricula);
        m.put("modelo", modelo);
        m.put("fabricante", fabricante);
        m.put("capacidad", String.valueOf(capacidad));
        return m;
    }

    @Override
    public String toString() {
        return "Avion{matricula=" + matricula + ", modelo=" + modelo + ", fabricante=" + fabricante
            + ", capacidad=" + capacidad + "}";
    }
}
