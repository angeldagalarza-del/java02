package vic;

import vic.dominio.Medicina;
import vic.presentacion.MedicinaHTML;
import vic.infraestructura.MedicinaRepositorio;
import vic.aplicacion.MedicinaRepositorioFactory;

import java.util.List;
import java.util.ArrayList;

public class App{
  public static void main(String[] args){

    Configuracion config = Configuracion.get();

    MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                                 config.getTipoArchivo(),
                                 config.getNombreArchivo() );
    List<Medicina> lista = repo.getAll();

    MedicinaHTML html = new MedicinaHTML();
    html.show(lista);

  }
}


