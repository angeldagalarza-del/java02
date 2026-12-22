package vic.dominio;

import java.util.LinkedHashMap;
import java.util.Map;

public class Aeropuerto implements Registro {
    private String codigo;
    private String nombre;
    private String ciudad;
    private String pais;

    public Aeropuerto(String codigo, String nombre, String ciudad, String pais) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
    }

    public static Aeropuerto desdeMapa(Map<String, String> m) {
        return new Aeropuerto(m.get("codigo"), m.get("nombre"), m.get("ciudad"), m.get("pais"));
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
    public String getPais() { return pais; }

    @Override
    public Map<String, String> aMapa() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("codigo", codigo);
        m.put("nombre", nombre);
        m.put("ciudad", ciudad);
        m.put("pais", pais);
        return m;
    }

    @Override
    public String toString() {
        return "Aeropuerto{codigo=" + codigo + ", nombre=" + nombre + ", ciudad=" + ciudad + ", pais=" + pais + "}";
    }
}
