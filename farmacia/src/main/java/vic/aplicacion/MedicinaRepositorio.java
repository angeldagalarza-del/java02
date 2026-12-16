package vic.aplicacion;

import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioTXT;
import vic.infraestructura.MedicinaRepositorioJSON;

public class MedicinaRepositorioFactory{
  public MedicinaRepositorio get(String tipoArchivo, String nombreArchivo){
    switch(tipoArchivo){
      case "TXT"  -> { return new MedicinaRepositorioTXT(nombreArchivo); }
      case "JSON" -> {return new MedicinaRepositorioJSON(nombreArchivo); }
      default -> { throw new RuntimeException("Error al crear el repositorio");}
    }
  }
}
