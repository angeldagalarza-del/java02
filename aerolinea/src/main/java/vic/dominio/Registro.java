package vic.dominio;

import java.util.Map;

/** Todo objeto del dominio (Aeropuerto, Avion...) sabe devolver sus campos como pares nombre → valor. */
public interface Registro {
    Map<String, String> aMapa();
}
