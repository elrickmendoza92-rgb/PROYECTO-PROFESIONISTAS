package Dominio;

public class Informatica extends Profesionistas{

	private String pc;
	private String lenguajesProg;
	
	
	public Informatica(long cedula, String especialidad, String pc, String lenguajesProg) {
		super(cedula, especialidad); //Es para herencia
		this.pc = pc;
		this.lenguajesProg = lenguajesProg;
	}


	@Override
	public String toString() {
		return "Informatica [pc=" + pc + ", lenguajesProg=" + lenguajesProg + ", getCedula()=" + getCedula()
				+ ", getEspecialidad()=" + getEspecialidad() + "]\n";
	}


	public String getPc() {
		return pc;
	}


	public void setPc(String pc) {
		this.pc = pc;
	}


	public String getLenguajesProg() {
		return lenguajesProg;
	}


	public void setLenguajesProg(String lenguajesProg) {
		this.lenguajesProg = lenguajesProg;
	}
	
	
	
	

}
