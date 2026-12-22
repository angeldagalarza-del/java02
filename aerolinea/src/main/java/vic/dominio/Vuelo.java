package vic.dominio;

import java.util.LinkedHashMap;
import java.util.Map;

public class Vuelo implements Registro {
    private String codigo;
    private String matricula;
    private String origen;
    private String destino;
    private String fecha;
    private String hora;

    public Vuelo(String codigo, String matricula, String origen, String destino, String fecha, String hora) {
        this.codigo = codigo;
        this.matricula = matricula;
        this.origen = origen;
        this.destino = destino;
        this.fecha = fecha;
        this.hora = hora;
    }

    public static Vuelo desdeMapa(Map<String, String> m) {
        return new Vuelo(m.get("codigo"), m.get("matricula"), m.get("origen"), m.get("destino"),
            m.get("fecha"), m.get("hora"));
    }

    public String getCodigo() { return codigo; }
    public String getMatricula() { return matricula; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }

    @Override
    public Map<String, String> aMapa() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("codigo", codigo);
        m.put("matricula", matricula);
        m.put("origen", origen);
        m.put("destino", destino);
        m.put("fecha", fecha);
        m.put("hora", hora);
        return m;
    }

    @Override
    public String toString() {
        return "Vuelo{codigo=" + codigo + ", matricula=" + matricula + ", origen=" + origen
            + ", destino=" + destino + ", fecha=" + fecha + ", hora=" + hora + "}";
    }
}
