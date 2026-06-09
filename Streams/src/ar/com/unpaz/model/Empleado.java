package ar.com.unpaz.model;

public class Empleado {
    private int legajo;
    private String nombre;
    private double sueldo;

    public Empleado(int legajo, String nombre, double sueldo) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    public int getLegajo() { return legajo; }
    public String getNombre() { return nombre; }
    public double getSueldo() { return sueldo; }

    @Override
    public String toString() {
        return "Empleado [Legajo=" + legajo + ", Nombre=" + nombre + ", Sueldo=$" + sueldo + "]";
    }
}
