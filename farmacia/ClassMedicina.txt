public class Medicina
{
	//definición de atributos
	private String código ;
	private String medicina;
	private String laboratorio;

	//método constructor
	public Medicina(String código, String Nombre, String laboratorio){
	this.codigo = código;
	this.nombre = nombre;
	this.laboratorio = laboratorio;
	}

	//Metodos para acceder a los atributos
	public String getCodigo(){
	return this.codigo;
	}
	public String getNombre(){
	return this.nombre;
	}
	public String getLaboratorio(){
	return this.laboratorio;
	}
	
}