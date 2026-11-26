package kata1;

public class Auto extends Vehiculo {

    private int cantidadPuertas;

    // El super sirve para enviar estos datos al constructor de Vehiculo
    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo() {
        // Primero mostramos la información que viene de Vehiculo
        super.mostrarInfo();

        System.out.println("Cantidad de puertas: " + cantidadPuertas);
    }
}