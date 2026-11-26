package kata2;

public abstract class Figura {

    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // Cada figura va a calcular su área de una forma diferente
    public abstract double calcularArea();
}
