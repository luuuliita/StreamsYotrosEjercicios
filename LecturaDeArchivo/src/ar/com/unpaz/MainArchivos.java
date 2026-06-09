package ar.com.unpaz;

import java.util.Scanner;

public class MainArchivos {
    public static void main(String[] args) {
        ClienteService servicio = new ClienteServiceImpl();
        Scanner scanner = new Scanner(System.in);
        String opcion;

        String ruta = "clientes.txt"; 

        do {
            System.out.println("--lectura de archivos--");
            System.out.println("1. Leer archivo y cargar objetos");
            System.out.println("2. Listar todos los clientes cargados");
            System.out.println("3. Mostrar el cliente con saldo mayor");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextLine();

            switch (opcion) {
                case "1" -> servicio.cargarClientesDesdeArchivo(ruta);
                case "2" -> {
                    System.out.println("--- LISTA DE CLIENTES ---");
                    servicio.mostrarClientes();
                }
                case "3" -> {
                    System.out.println("--- RESULTADO MÁXIMO ---");
                    servicio.mostrarClienteMayorSaldo();
                }
                case "0" -> System.out.println("Saliendo del sistema--");
                default -> System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("0"));

        scanner.close();
    }
}