/** Formatos de archivo soportados. El formato se detecta por el CONTENIDO, no por el nombre del archivo. */
public enum Formato {
    JSON(new LectorJson()),
    TXT(new LectorTxt());

    private final Lector lector;

    Formato(Lector lector) { this.lector = lector; }

    public Lector getLector() { return lector; }

    public static Formato detectar(String contenido) {
        String t = contenido.trim();
        return (t.startsWith("[") || t.startsWith("{")) ? JSON : TXT;
    }
}
