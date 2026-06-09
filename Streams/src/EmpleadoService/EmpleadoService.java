package EmpleadoService;

import ar.com.unpaz.model.Empleado;

public interface EmpleadoService {
    void agregarEmpleado(Empleado emp);
    void mostrarSueldosMayoresA200000();
    double obtenerSueldoPromedio();
    void mostrarEmpleadoMayorSueldo();
    void ordenarPorSueldoMayorAMenor();
    long contarEmpleadosMasDe300000();
}