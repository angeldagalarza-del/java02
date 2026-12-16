package vic.aplicacion;

import vic.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory{
  public statis get(){
  String contenido = Files.readString(Path.of("config.json"));
  JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
  for (JsonElement elemento : datos){
    JsonObject campos = elemento.getAsJsonObject();
    Configuracion config = new Configuracion(
        campos.get("tipoArchivo").getAsString(),
        campos.get("nombreArchivo").getAsString(),
        campos.get("tipoSalida").getAsString(),
        campos.get("nombreArchivoHTML").getAsString(),
        campos.get("nombrePlantillaHTML").getAsString()
    return config;
    );
  }
}

