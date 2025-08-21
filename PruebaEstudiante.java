import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class PruebaEstudiante {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Solicitar datos del estudiante
        System.out.println("=== REGISTRO DE ESTUDIANTE ===");
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        
        System.out.print("Apellido Paterno: ");
        String apellidoPaterno = entrada.nextLine();
        
        System.out.print("Apellido Materno: ");
        String apellidoMaterno = entrada.nextLine();
        
        System.out.print("Fecha de Nacimiento (dd/MM/yyyy): ");
        String fechaStr = entrada.nextLine();
        Date fechaNacimiento = parseFecha(fechaStr);
        
        System.out.print("ID del estudiante: ");
        String id = entrada.nextLine();
        
        System.out.print("Carrera: ");
        String carrera = entrada.nextLine();
        
        System.out.print("Título (Licenciatura, Master, Ph.D): ");
        String titulo = entrada.nextLine();
        
        System.out.print("Año de graduación esperado: ");
        int anioGraduacion = entrada.nextInt();
        entrada.nextLine(); // Limpiar buffer
        
        // Crear objeto Estudiante
        Estudiante estudiante = new Estudiante(nombre, apellidoPaterno, apellidoMaterno,
                                             fechaNacimiento, id, carrera, titulo, anioGraduacion);
        
        // Mostrar datos del estudiante
        System.out.println("\n=== DATOS DEL ESTUDIANTE ===");
        System.out.println(estudiante.toString());
        
        // Solicitar calificaciones
        System.out.print("\nNúmero de calificaciones: ");
        int numCalificaciones = entrada.nextInt();
        entrada.nextLine(); // Limpiar buffer
        
        String[] calificaciones = new String[numCalificaciones];
        System.out.println("Ingrese las calificaciones (A, A-, B+, B, B-, C+, C, D, F):");
        
        for (int i = 0; i < numCalificaciones; i++) {
            System.out.print("Calificación " + (i + 1) + ": ");
            calificaciones[i] = entrada.nextLine();
        }
        
        // Calcular promedio
        estudiante.calcularPromedio(calificaciones);
        
        // Mostrar promedio
        System.out.println("\nPromedio de calificaciones: " + estudiante.obtenerPromedio());
        
        // Preguntar por cambio de carrera
        System.out.print("\n¿Desea cambiar la carrera del estudiante? (si/no): ");
        String respuesta = entrada.nextLine();
        
        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Nueva carrera: ");
            String nuevaCarrera = entrada.nextLine();
            estudiante.cambiarCarrera(nuevaCarrera);
            System.out.println("Nueva carrera: " + estudiante.obtenerCarrera());
        }
        
        System.out.println("\n=== FIN DEL PROGRAMA ===");
        entrada.close();
    }
    
    private static Date parseFecha(String fechaStr) {
        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            return formato.parse(fechaStr);
        } catch (Exception e) {
            System.out.println("Formato de fecha incorrecto. Usando fecha actual.");
            return new Date();
        }
    }
}