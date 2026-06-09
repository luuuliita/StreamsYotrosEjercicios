package inicio;

import java.util.Scanner;

import EmpleadoService.EmpleadoServiceImpl;
import ar.com.unpaz.model.Empleado;

public class Main {
	public static void main(String[] args) {
	        EmpleadoServiceImpl servicio = new EmpleadoServiceImpl();
	        Scanner scanner = new Scanner(System.in);
	        String opcion;

	        servicio.agregarEmpleado(new Empleado(101, "Juan", 180000.0));
	        servicio.agregarEmpleado(new Empleado(102, "Ana", 350000.0));
	        servicio.agregarEmpleado(new Empleado(103, "Pedro", 240000.0));
	        servicio.agregarEmpleado(new Empleado(104, "María", 420000.0));

	        do {
	            System.out.println(" REPASO DE STREAMS ");
	            System.out.println("1. Mostrar empleados con sueldo > 200.000");
	            System.out.println("2. Mostrar sueldo promedio");
	            System.out.println("3. Mostrar empleado con mayor sueldo");
	            System.out.println("4. Ordenar empleados de mayor a menor sueldo");
	            System.out.println("5. Contar cuántos ganan más de 300.000");
	            System.out.println("0. Salir");
	            System.out.print("Seleccione una opción: ");
	            opcion = scanner.nextLine();

	            switch (opcion) {
	                case "1" -> servicio.mostrarSueldosMayoresA200000();
	                case "2" -> System.out.println("El sueldo promedio es: $" + servicio.obtenerSueldoPromedio());
	                case "3" -> {
	                    System.out.println();
	                    servicio.mostrarEmpleadoMayorSueldo();
	                }
	                case "4" -> {
	                    System.out.println();
	                    servicio.ordenarPorSueldoMayorAMenor();
	                }
	                case "5" -> System.out.println("Cantidad de empleados con sueldo > 300.000: " + servicio.contarEmpleadosMasDe300000());
	                case "0" -> System.out.println("Saliendo...");
	                default -> System.out.println("Opción inválida.");
	            }
	        } while (!opcion.equals("0"));

	        scanner.close();
	    }
	}	
	

