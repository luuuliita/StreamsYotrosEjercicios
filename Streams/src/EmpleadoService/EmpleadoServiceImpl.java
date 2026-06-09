package EmpleadoService;

import java.util.ArrayList;
import java.util.Optional;

import ar.com.unpaz.model.Empleado;

public class EmpleadoServiceImpl implements EmpleadoService {
    private ArrayList<Empleado> listaEmpleados = new ArrayList<>();

    @Override
    public void agregarEmpleado(Empleado emp) {
        listaEmpleados.add(emp);
    }

    @Override
    public void mostrarSueldosMayoresA200000() {
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay empleados en el sistema.");
            return;
        }
        System.out.println("--- Empleados con sueldo > $200.000 ---");
        listaEmpleados.stream()
                .filter(e -> e.getSueldo() > 200000.0)
                .forEach(e -> System.out.println(e));
    }

    @Override
    public double obtenerSueldoPromedio() {
        if (listaEmpleados.isEmpty()) return 0.0;

        double sumaTotal = listaEmpleados.stream()
                .map(e -> e.getSueldo())
                .reduce(0.0, (suma, sueldo) -> suma + sueldo);

        return sumaTotal / listaEmpleados.size();
    }

    @Override
    public void mostrarEmpleadoMayorSueldo() {
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay empleados cargados.");
            return;
        }

        Optional<Empleado> mayor = listaEmpleados.stream()
                .max((e1, e2) -> Double.compare(e1.getSueldo(), e2.getSueldo()));

        if (mayor.isPresent()) {
            System.out.println("Empleado con mayor sueldo: " + mayor.get());
        }
    }

    @Override
    public void ordenarPorSueldoMayorAMenor() {
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay empleados para ordenar.");
            return;
        }
        System.out.println("--- Empleados ordenados de Mayor a Menor sueldo ---");
        listaEmpleados.stream()
             
                .sorted((e1, e2) -> Double.compare(e2.getSueldo(), e1.getSueldo()))
                .forEach(e -> System.out.println(e));
    }

    @Override
    public long contarEmpleadosMasDe300000() {
        if (listaEmpleados.isEmpty()) return 0;

        return listaEmpleados.stream()
                .filter(e -> e.getSueldo() > 300000.0)
                .count();
		
	}
}