public class Proyecto {
    private String nombre;
    private String codigo;
    private Empleado empleado;

    public Proyecto(String nombre, String codigo, Empleado empleado) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.empleado = empleado;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
