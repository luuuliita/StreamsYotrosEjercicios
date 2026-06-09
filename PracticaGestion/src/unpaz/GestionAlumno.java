package unpaz;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class GestionAlumno {

    public static void main(String[] args) {
        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add(new Alumno(2002, "Yamila", 8.5));
        alumnos.add(new Alumno(2003, "Lucas", 6.2));
        alumnos.add(new Alumno(2004, "Ana", 7.0));
        alumnos.add(new Alumno(2005, "Diego", 9.1));
        alumnos.add(new Alumno(2006, "Javier", 5.5));
        alumnos.add(new Alumno(2008, "Nicolas", 7.8));
        alumnos.add(new Alumno(2009, "Sofia", 6.9));
        alumnos.add(new Alumno(2010, "Carlos", 8.0));
        alumnos.add(new Alumno(2011, "Mariana", 4.3));
        alumnos.add(new Alumno(2012, "Esteban", 7.2));

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("GESTION DE ALUMNOS");
            System.out.println("1. Mostrar todos los alumnos");
            System.out.println("2. Buscar alumno por legajo");
            System.out.println("3. Mostrar alumnos con promedio mayor a 7");
            System.out.println("4. Obtener promedio general");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.println("LISTA DE ALUMNOS");
                    mostrarAlumnos(alumnos);
                }
                case 2 -> {
                    System.out.print("Ingrese el num de legajo a buscar: ");
                    int legajoBusqueda = scanner.nextInt();
                    Optional<Alumno> resultado = buscarPorLegajo(alumnos, legajoBusqueda);
                    
                    if (resultado.isPresent()) {
                        System.out.println("Encontrado: " + resultado.get());
                    } else {
                        System.out.println("No se encontro el legajo " + legajoBusqueda);
                    }
                }
                case 3 -> {
                    System.out.println("ALUMNOS CON PROMEDIO MAYOR A 7");
                    mostrarPromediosMayoresA7(alumnos);
                }
                case 4 -> {
                    System.out.println("PROMEDIO GENERAL");
                    double promedioGeneral = calcularPromedioGeneral(alumnos);
                    System.out.println("El promedio general es: " + promedioGeneral);
                }
                case 0 -> System.out.println("Saliendo del sistema---");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    public static void mostrarAlumnos(List<Alumno> lista) {
        lista.stream().forEach(a -> System.out.println(a));
    }

    public static Optional<Alumno> buscarPorLegajo(List<Alumno> lista, int legajo) {
        return lista.stream()
                    .filter(a -> a.getLegajo() == legajo)
                    .findFirst();
    }

    public static void mostrarPromediosMayoresA7(List<Alumno> lista) {
        lista.stream()
             .filter(a -> a.getPromedio() > 7.0)
             .forEach(a -> System.out.println(a));
    }

    public static double calcularPromedioGeneral(List<Alumno> lista) {
        if (lista.isEmpty()) return 0.0;
        
        double sumaTotal = lista.stream()
                                .map(a -> a.getPromedio())
                                .reduce(0.0, (suma, p) -> suma + p);
                                
        return sumaTotal / lista.size();
    }
}
