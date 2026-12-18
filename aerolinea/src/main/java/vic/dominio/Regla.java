package vic.dominio;

/** Reglas de validación que se pueden asignar a un campo. */
public enum Regla {
    TEXTO("un texto no vacío"),
    ENTERO("un número entero mayor que 0"),
    DECIMAL("un número mayor que 0 (ej. 45.50)"),
    CEDULA("10 dígitos"),
    TELEFONO("10 dígitos"),
    FECHA("una fecha real con formato aaaa-mm-dd"),
    HORA("una hora con formato h:mm o hh:mm (00:00 a 23:59)");

    private final String descripcion;

    Regla(String descripcion) { this.descripcion = descripcion; }

    public String getDescripcion() { return descripcion; }
}
