package vic.aplicacion;

import vic.dominio.Registro;
import vic.dominio.TipoDato;

import java.util.ArrayList;
import java.util.List;

/** Lo que devuelve el Cargador: los objetos válidos y los mensajes de los registros rechazados. */
public class Resultado {
    private final String archivo;
    private final TipoDato tipo;
    private final String formato;
    private final List<Registro> validos = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    public Resultado(String archivo, TipoDato tipo, String formato) {
        this.archivo = archivo;
        this.tipo = tipo;
        this.formato = formato;
    }

    public void agregarValido(Registro r) { validos.add(r); }
    public void agregarError(String mensaje) { errores.add(mensaje); }

    public String getArchivo() { return archivo; }
    public TipoDato getTipo() { return tipo; }
    public String getFormato() { return formato; }
    public List<Registro> getValidos() { return validos; }
    public List<String> getErrores() { return errores; }
}
