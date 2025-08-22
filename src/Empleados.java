//Importamos la paqueteria requerida para el atributo
import java.time.LocalDate;

public class Empleados {
    // Atributos
    private int idEmpleado;
    private String nombreEmpleado;
    private String apellidos;
    private String puesto;
    private LocalDate fechaIngreso;

    // Constructor vacío
    public Empleados() {
    }

    // Constructor con todos los parámetros
    public Empleados(int idEmpleado, String nombreEmpleado, String apellidos, String puesto, LocalDate fechaIngreso) {
        this.idEmpleado = idEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.fechaIngreso = fechaIngreso;
    }

    // Método toString
    @Override
    public String toString() {
        return "Empleados [idEmpleado=" + idEmpleado +
               ", nombreEmpleado=" + nombreEmpleado +
               ", apellidos=" + apellidos +
               ", puesto=" + puesto +
               ", fechaIngreso=" + fechaIngreso + "]";
    }

    // Getters y Setters
    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
}