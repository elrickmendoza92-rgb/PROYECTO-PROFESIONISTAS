package Implementacion;

import java.util.HashMap;

import Dominio.Informatica;
import Interface.MetodosInformatica;

public class LogicaMetodosInforma implements MetodosInformatica{
	
	private HashMap<Long, Informatica> hashMapRegistros = new HashMap<Long, Informatica>();

	@Override
	public void guardar(Informatica informatica) {
		// TODO Auto-generated method stub
		hashMapRegistros.put(informatica.getCedula(), informatica);
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		System.out.println(hashMapRegistros);
	}

	@Override
	public Informatica buscar(long cedula) {
		// TODO Auto-generated method stub
		return hashMapRegistros.get(cedula);
	}

	@Override
	public void editar(Informatica informatica) {
		// TODO Auto-generated method stub
		hashMapRegistros.put(informatica.getCedula(), informatica);
	}

	@Override
	public void eliminar(long cedula) {
		// TODO Auto-generated method stub
		hashMapRegistros.remove(cedula);
	}
	
	

}
