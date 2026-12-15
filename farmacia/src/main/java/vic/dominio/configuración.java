pickage vic.dominioL;
 public class Configuracion{
 	// Atributos
  private String tipoArchivo;
  private String nombreArchivo;
  private String tipoSalida;
  private String nombreArchivoHTML;
  private String nombrePlantillaHTML;
  // Contructor
  public Configuracion (
    String tipoArchivo
    String nombreArchivo
    String tipoSalida
    String nombreArchivoHTML
    String nombrePlantillaHTML
    ){
    this.tipoArchivo         = tipoArchivo;
    this.nombreArchivo       = nombreArchivo;
    this.tipoSalida          = ;
    this.nombreArchivoHTML   = nombreArchivoHTML;
    this.nombrePlantillaHTML = nombrePlantillaHTML;
  }
  //Métodos getters
  public String getTipoArchivo()        { return tipoArchivo;}
  public String getnombreArchivo()      { return nombreArchivo;}
  public String getTipoSalida()         { return tipoArchivo;}
  public String getnombreArchivoHTML()  { return nombreArchivoHTML;}
  public String getnombrePlantillaHTML(){ return nombrePlantillaHTML;}

}
