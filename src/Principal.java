//importamos la paqueteria requerida para este atributo
import java.time.LocalDate;

public class Principal {
    public static void main(String[] args) {

        // Instancia usando constructor vacío
        Empleados emp1 = new Empleados();
        emp1.setIdEmpleado(0001);
        emp1.setNombreEmpleado("Juan");
        emp1.setApellidos("Pérez García");
        emp1.setPuesto("Cajero");
        emp1.setFechaIngreso(LocalDate.of(2023, 5, 15));

        // Mostrar datos usando getters
        System.out.println("Datos del empleado 1");
        System.out.println("ID: " + emp1.getIdEmpleado());
        System.out.println("Nombre: " + emp1.getNombreEmpleado());
        System.out.println("Apellidos: " + emp1.getApellidos());
        System.out.println("Puesto: " + emp1.getPuesto());
        System.out.println("Fecha de Ingreso: " + emp1.getFechaIngreso());

        System.out.println(); // Línea en blanco

        // Instancia usando constructor con parámetros
        Empleados emp2 = new Empleados(
                0002,
                "María",
                "López Hernández",
                "Gerente de Sucursal",
                LocalDate.of(2020, 2, 10)
        );

        // Mostrar datos usando toString
        System.out.println("Datos del empleado 2");
        System.out.println(emp2);
    }
}
