import java.util.InputMismatchException;
import java.util.Scanner;

public class Main{
    public static void main(String arg[]){
        Scanner scan = new Scanner(System.in);
        try {
            System.out.print("Ingrese el NDI del empleado: ");
            String dni = scan.nextLine();
            System.out.print("Ingrese el nombre del empleado: ");
            String nombre = scan.nextLine();
            System.out.print("Ingrese el salario base del empleado: ");
            double salario = scan.nextDouble();
            System.out.print("Ingrese el pago por hor del empleado: ");
            double pagoPorHora = scan.nextDouble();
            System.out.print("Ingrese las goras trabajadas en el mes del empleado: ");
            int horasTrabajadasMes = scan.nextInt();
            
    
            EmpleadoMedioTiempo empleado1 = new EmpleadoMedioTiempo(dni, nombre, salario, pagoPorHora, horasTrabajadasMes);
            
            scan.nextLine();
            System.out.println("Empleado Registrado exitosamente!!!!!!!.....");
            System.out.println("Detalles del empleado");
            System.out.println("Nombre: "+ empleado1.getNombre());
            System.out.println("DNI; " + empleado1.getDni());
            System.out.println("Salario: " + empleado1.getSalarioBase());
            System.out.println("Pago por hora del empleado: " + empleado1.getPagoPorHora());
            System.out.println("Horas trabajadas en el mes: " + empleado1.getHorasTrabajadasMes());
            System.out.println("------------------------------------------------------------");
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ser un numero valido......");
            return;
        }
        
        System.out.println("Total de empleados registrados: " + Empleado.getContadorEmpleados());

        
    }
}
