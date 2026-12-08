public class EmpTecnico extends Empleado implements AsignableEnEmpresa{
    private String especialidad;
    private boolean asignado;

    public EmpTecnico(String dni, String nombre, double sueldoBasico, String especialidad, boolean asignado) {
        super(dni, nombre, sueldoBasico);
        this.especialidad = especialidad;
        this.asignado = asignado;
    }

    @Override
    public void asignarAProyecto(Proyecto proyecto) {
        asignado = true;
    }

    @Override
    public double cobrarSueldo() {
        return getSueldoBasico() * 1.2;
    }

    @Override
    public String toString() {
        return "EmpTecnico{" +
                "especialidad='" + especialidad + '\'' +
                ", asignado=" + asignado +
                ", sueldo="  +
                '}';
    }


}
