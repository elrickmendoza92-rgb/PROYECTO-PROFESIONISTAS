package Dominio;

//Abstract class o super Clase -- no se puede instanciar solamente se puede heredar
public abstract class Profesionistas {
	
	private long cedula;
	private String especialidad;
	
	public Profesionistas(long cedula, String especialidad) {
		this.cedula = cedula;
		this.especialidad = especialidad;
	}
	
	public long getCedula() {
		return cedula;
	}
	public void setCedula(long cedula) {
		this.cedula = cedula;
	}
	public String getEspecialidad() {
		return especialidad;
	}
	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	
	

}
