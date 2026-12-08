public class EmpConsultor extends Empleado {
    private int horasTrabajadas;

    public EmpConsultor(String dni, String nombre, double sueldoBasico, int horasTrabajadas) {
        super(dni, nombre, sueldoBasico);
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double cobrarSueldo() {
        return getSueldoBasico() + horasTrabajadas * 5000;
    }
}
