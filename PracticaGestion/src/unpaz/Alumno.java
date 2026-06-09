package unpaz;

public class Alumno {
    private int legajo;
    private String nombre;
    private double promedio;

    public Alumno(int legajo, String nombre, double promedio) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.promedio = promedio;
    }

    public int getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    @Override
    public String toString() {
        return "Alumno | Legajo=" + legajo + ", Nombre=" + nombre + ", Promedio=" + promedio + "|";
    }
}
