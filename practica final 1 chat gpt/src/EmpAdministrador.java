public class EmpAdministrador extends Empleado {
    private int proyectosDelegados;

    public EmpAdministrador(String dni, String nombre, double sueldoBasico, int proyectosDelegados) {
        super(dni, nombre, sueldoBasico);
        this.proyectosDelegados = proyectosDelegados;
    }

    @Override
    public double cobrarSueldo() {
        return getSueldoBasico() + proyectosDelegados * getSueldoBasico() * 0.15;
    }

    @Override
    public String toString() {
        return "EmpAdministrador{" +
                "proyectosDelegados=" + proyectosDelegados +
                '}';
    }
}
