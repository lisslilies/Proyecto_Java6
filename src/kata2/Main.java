package kata2;

public class Main {

    public static void main(String[] args) {

        // Guardamos diferentes figuras dentro de un mismo array
        Figura[] figuras = new Figura[2];

        figuras[0] = new Circulo(5);
        figuras[1] = new Rectangulo(4, 6);

        // Se ejecuta el calcularArea correspondiente a cada figura
        for (Figura figura : figuras) {
            System.out.println(figura.nombre + ": " + figura.calcularArea());
        }
    }
}