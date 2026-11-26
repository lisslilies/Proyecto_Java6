package kata4;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Animal> animales = new ArrayList<>();

        animales.add(new Perro("Rocco"));
        animales.add(new Gato("Mimi"));
        animales.add(new Vaca("Lola"));

        // Todos se guardan como Animal,
        // pero cada uno hace su propio sonido
        for (Animal animal : animales) {

            animal.describirAnimal();
            animal.hacerSonido();

            System.out.println("--------------------");
        }
    }
}