package Inicio;

import java.util.List;
import java.util.Scanner;
import Service.PersonaService;
import Service.PersonaServiceImpl;

public class Main {

	public static void main(String[] args) {
		PersonaService service = new PersonaServiceImpl();
		Scanner scanner = new Scanner(System.in);
		String opcion;
		do {
			System.out.println("Menú de opciones ");
			System.out.println("1) Cargar archivos");
			System.out.println("2) mostrar personas");
			System.out.println("3) mostrar unicamente nombres");
			System.out.println("4) mostrar personas mayores de edad");
			System.out.println("5) mostrar nombres de personas mayores de edad");
			System.out.println("6) mostrar todos los nombres en mayuscula");
			System.out.println("7) obtener y listar nueva lista de nombres");
			System.out.println("8) indicar cantidad de personas mayores de edad");
			System.out.println("9) verificar si existe un menor de 10 años");
			System.out.println("0) salir del sistema");
			System.out.print("Seleccione una opcion");
			
			opcion = scanner.nextLine();
			System.out.println();
			switch(opcion) {
			case "1": 
				service.cargarDesdeArchivo("personas.txt");
			break;	
			
			case "2":
				service.mostrarTodas();
			break;
			
			case "3":
				service.mostrarSoloNombres();
				break;
				
			case "4":
				service.mostrarMayoresDeEdad();
				break;
			case "5":
				service.mostrarNombresMayoresdeEdad();
				break;
			case "6":
				service.mostrarNombresEnMayusculas();
				break;
			case "7":
				List<String> nombres = service.obtenerListaNombres();
				if(!nombres.isEmpty()) {
					System.out.println("contenido de la nueva lista de nombres: ");
					nombres.forEach(System.out::print);
				}
				break;
			
			case "8":
				service.indicarCantidadMayoresDeEdad();
				break;
				
			case "9":
				service.verificarMenoresDeDiezAnios();
				break;
				
			case "0":
				System.out.println("Saliendo del sistema--");
				break;
				
				default: System.out.println("opcion invalida");
				break;
				
			}
			System.out.println();
		}
		while(!opcion.equals("0"));
			
			scanner.close();
		
	}

}
