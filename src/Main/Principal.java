package Main;

import java.util.Scanner;

import Dominio.Informatica;
import Implementacion.LogicaMetodosInforma;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String pc;
		String lenguajesProg;
		long cedula = 0;

		Scanner lectura = null;
		Informatica informatica = null;
		int menuPrin;
		
		LogicaMetodosInforma imp = new LogicaMetodosInforma();
		
		do {
			System.out.println("***MENU PRINCIPAL****");
			System.out.println("1---ALTA");
			System.out.println("2---MOSTRAR");
			System.out.println("3---BUSCAR");
			System.out.println("4---EDITAR");
			System.out.println("5---ELIMINAR");
			System.out.println("6--SALIR");
			lectura = new Scanner(System.in);
			menuPrin = lectura.nextInt();
			
			switch (menuPrin) {
			case 1:
				try {
					System.out.println("Ingrese la pc");
					lectura = new Scanner(System.in);
					pc=lectura.nextLine();
					
					System.out.println("ingrese la cedula");
					lectura = new Scanner(System.in);
					cedula=lectura.nextLong();
					
					System.out.println("Ingrese el lenguaje de programacion");
					lectura = new Scanner(System.in);
					lenguajesProg = lectura.nextLine();
					
					String lenguajeProg = null;
					//Crear el objeto
					informatica = new Informatica(cedula, pc, lenguajeProg, lenguajeProg);
					
					//guardar
					imp.guardar(informatica);
					System.out.println("Se guardo");
				}catch(Exception e) {
					System.out.println("No se guardo");
				}
				break;
			case 2:
				imp.mostrar();
				break;
			case 3:
				System.out.println("Ingrese el registro de la cedula a buscar");
				lectura = new Scanner(System.in);
				cedula=lectura.nextLong();
				
				//buscar
				informatica=imp.buscar(cedula);
				if(informatica !=null) {
					System.out.println("Se encontro el registro "+informatica);
					
					//editar
					System.out.println("Ingrese el nuevo registro de pc "+informatica);
					lectura=new Scanner(System.in);
					pc=lectura.nextLine();
					
					//Actualizar el objeto
					informatica.setPc(pc);
					
					//Actualizar el hashMap
					imp.editar(informatica);
				}else
					System.out.println("No se encontro ");
				break;
			case 4:
				System.out.println("Ingrese el nuevo registro a editar de pc");
				lectura=new Scanner(System.in);
				pc=lectura.nextLine();
				
				imp.editar(informatica);
				
				//buscar
				informatica = imp.buscar(cedula);
				if(informatica != null)
					System.out.println("Se encontro el registro"+informatica);
		
				else
					System.out.println("No se encontro");
				
				
				break;
			case 5:
				System.out.println("Ingrese la cedula");
				lectura= new Scanner(System.in);
				cedula=lectura.nextLong();
				
				//eliminar
				imp.eliminar(cedula);
				System.out.println("Se elimino");
				break;
			case 6:
				break;
			}
		}while (menuPrin <6);
		
	}
}