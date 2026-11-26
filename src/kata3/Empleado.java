package kata3;

public abstract class Empleado {

    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    // Cada tipo de empleado calcula su sueldo de manera diferente
    public abstract double calcularSueldo();
}