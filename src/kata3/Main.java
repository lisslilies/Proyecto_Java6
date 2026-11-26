package kata3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Ana", 500000));
        empleados.add(new EmpleadoTemporal("Juan", 15000, 20));
        empleados.add(new EmpleadoPlanta("Laura", 600000));

        // Recorremos la lista y calculamos cada sueldo
        for (Empleado empleado : empleados) {

            System.out.println("Empleado: " + empleado.nombre);
            System.out.println("Sueldo: $" + empleado.calcularSueldo());

            // Comprobamos qué tipo de empleado es
            if (empleado instanceof EmpleadoPlanta) {

                System.out.println("Tipo: Empleado de planta");

                // Downcasting seguro porque antes comprobamos el tipo
                EmpleadoPlanta empleadoPlanta = (EmpleadoPlanta) empleado;

            } else if (empleado instanceof EmpleadoTemporal) {

                System.out.println("Tipo: Empleado temporal");

                // Downcasting seguro porque antes comprobamos el tipo
                EmpleadoTemporal empleadoTemporal = (EmpleadoTemporal) empleado;
            }

            System.out.println("--------------------");
        }
    }
}