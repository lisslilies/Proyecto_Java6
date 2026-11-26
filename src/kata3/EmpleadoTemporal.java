package kata3;

public class EmpleadoTemporal extends Empleado {

    private double pagoPorDia;
    private int cantidadDias;

    public EmpleadoTemporal(String nombre, double pagoPorDia, int cantidadDias) {
        super(nombre);
        this.pagoPorDia = pagoPorDia;
        this.cantidadDias = cantidadDias;
    }

    @Override
    public double calcularSueldo() {
        return pagoPorDia * cantidadDias;
    }
}