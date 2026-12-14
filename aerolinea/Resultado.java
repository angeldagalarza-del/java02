import java.util.ArrayList;
import java.util.List;

/** Lo que devuelve el Cargador: los objetos válidos y los mensajes de los registros rechazados. */
public class Resultado {
    private final String archivo;
    private final TipoDato tipo;
    private final Formato formato;
    private final List<Object> validos = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    public Resultado(String archivo, TipoDato tipo, Formato formato) {
        this.archivo = archivo;
        this.tipo = tipo;
        this.formato = formato;
    }

    public void agregarValido(Object o) { validos.add(o); }
    public void agregarError(String mensaje) { errores.add(mensaje); }

    public String getArchivo() { return archivo; }
    public TipoDato getTipo() { return tipo; }
    public Formato getFormato() { return formato; }
    public List<Object> getValidos() { return validos; }
    public List<String> getErrores() { return errores; }
}
