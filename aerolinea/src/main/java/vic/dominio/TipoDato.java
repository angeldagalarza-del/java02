package vic.dominio;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

/** Los tipos de datos que la app sabe leer: cada uno trae su "fábrica" y su esquema de validación. */
public enum TipoDato {
    AEROPUERTO("Aeropuertos", Aeropuerto::desdeMapa, esquema(
        "codigo", Regla.TEXTO, "nombre", Regla.TEXTO, "ciudad", Regla.TEXTO, "pais", Regla.TEXTO)),
    AVION("Aviones", Avion::desdeMapa, esquema(
        "matricula", Regla.TEXTO, "modelo", Regla.TEXTO, "fabricante", Regla.TEXTO, "capacidad", Regla.ENTERO)),
    VUELO("Vuelos", Vuelo::desdeMapa, esquema(
        "codigo", Regla.TEXTO, "matricula", Regla.TEXTO, "origen", Regla.TEXTO,
        "destino", Regla.TEXTO, "fecha", Regla.FECHA, "hora", Regla.HORA)),
    PASAJERO("Pasajeros", Pasajero::desdeMapa, esquema(
        "cedula", Regla.CEDULA, "nombre", Regla.TEXTO, "apellido", Regla.TEXTO,
        "nacionalidad", Regla.TEXTO, "telefono", Regla.TELEFONO)),
    BOLETO("Boletos", Boleto::desdeMapa, esquema(
        "codigo", Regla.TEXTO, "cedula", Regla.CEDULA, "vuelo", Regla.TEXTO,
        "asiento", Regla.TEXTO, "precio", Regla.DECIMAL));

    private final String titulo;
    private final Function<Map<String, String>, Registro> fabrica;
    private final Map<String, Regla> esquema;

    TipoDato(String titulo, Function<Map<String, String>, Registro> fabrica, Map<String, Regla> esquema) {
        this.titulo = titulo;
        this.fabrica = fabrica;
        this.esquema = esquema;
    }

    public String getTitulo() { return titulo; }
    public Map<String, Regla> getEsquema() { return esquema; }
    public Registro crear(Map<String, String> registro) { return fabrica.apply(registro); }

    /** Arma un esquema campo → regla a partir de pares: "codigo", Regla.TEXTO, "precio", Regla.DECIMAL ... */
    private static Map<String, Regla> esquema(Object... pares) {
        Map<String, Regla> esquema = new LinkedHashMap<>();
        for (int i = 0; i < pares.length; i += 2) esquema.put((String) pares[i], (Regla) pares[i + 1]);
        return esquema;
    }

    /** Convierte lo que escribe el usuario ("vuelo", "Vuelos", "AVIONES"...) en un TipoDato. */
    public static TipoDato desde(String texto) throws AerolineaException {
        String t = texto == null ? "" : texto.trim().toUpperCase();
        for (TipoDato tipo : values())
            if (t.equals(tipo.name()) || t.equals(tipo.name() + "S") || t.equals(tipo.name() + "ES")) return tipo;
        throw new AerolineaException("Tipo de dato desconocido: '" + texto
            + "'. Use: aeropuerto, avion, vuelo, pasajero o boleto.");
    }
}
