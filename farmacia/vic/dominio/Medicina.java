package vic.dominio;
public class Medicina
{
 // definición de atributos 
  private String codigo;
  private String nombre;
  private String laboratorio;
  private String precio;
  private String cantidad;
 //Método constructor
  public Medicina (String codigo, String nombre, String laboratorio,String Precio,String cantidad){
	this.codigo = codigo;
	this.nombre = nombre;
	this.laboratorio = laboratorio;
	this.precio = precio;
	this.cantidad = cantidad;

  }
	// Metodos parta acceder a los atributos
	public String getCodigo(){
		return this.codigo;
  }
	// Metodos parta acceder a los atributos
	public String getNombre(){
		return this.nombre;
  }
	// Metodos parta acceder a los atributos
	public String getLaboratorio() {
    return this.laboratorio;
}

	// Metodos parta acceder a los atributos
	public String getPrecio(){
		return this.laboratorio;
  }	
	// Metodos parta acceder a los atributos
	public String getCantidad(){
		return this.laboratorio;
  }
}