import java.util.HashSet;
import java.util.Objects;

public class Proyecto {
    private String nombre;
    private String codigo;
    private HashSet<Empleado> empleados;

    public Proyecto(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        empleados = new HashSet<>();
    }

    public boolean agregarEmpleado(Empleado empleado){
        return empleados.add(empleado);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Proyecto proyecto)) return false;
        return Objects.equals(codigo, proyecto.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
