import java.util.Date;

public class Estudiante extends Persona {
    // Variables privadas
    private String id;
    private double promedioCalificaciones;
    private String carrera;
    private String titulo;
    private int anioGraduacion;

    // Constructor Estudiante
    public Estudiante(String nombre, String apellidoPaterno, 
                     String apellidoMaterno, Date fechaNacimiento,
                     String id, String carrera, String titulo, int anioGraduacion) {
        // Variables de instancia
        super(nombre, apellidoPaterno, apellidoMaterno, fechaNacimiento);
        this.id = id;
        this.carrera = carrera;
        this.titulo = titulo;
        this.anioGraduacion = anioGraduacion;
        this.promedioCalificaciones = 0.0;
    }

    // Metodo getter
    public String obtenerId() {
        return id;
    }

    public double obtenerPromedio() {
        return promedioCalificaciones;
    }

    public String obtenerCarrera() {
        return carrera;
    }

    public String obtenerTitulo() {
        return titulo;
    }

    public int obtenerAnioGraduacion() {
        return anioGraduacion;
    }

    // Método para cambiar carrera
    public void cambiarCarrera(String nuevaCarrera) {
        this.carrera = nuevaCarrera;
    }

    // Método para calcular promedio
    public void calcularPromedio(String[] calificaciones) {
        double suma = 0;
        for (String calificacion : calificaciones) {
            suma += convertirCalificacionAPuntos(calificacion);
        }
        this.promedioCalificaciones = suma / calificaciones.length;
    }

    private double convertirCalificacionAPuntos(String calificacion) {
        switch (calificacion.toUpperCase()) {
            case "A": return 4.0;
            case "A-": return 3.67;
            case "B+": return 3.33;
            case "B": return 3.0;
            case "B-": return 2.67;
            case "C+": return 2.33;
            case "C": return 2.0;
            case "D": return 1.0;
            case "F": return 0.0;
            default: return 0.0;
        }
    }

    @Override
    public String toString() {
        return "Estudiante:\n" +
               "Nombre: " + obtenerNombreCompleto() + "\n" +
               "Fecha Nacimiento: " + obtenerFechaNacimiento() + "\n" +
               "ID: " + id + "\n" +
               "Promedio: " + promedioCalificaciones + "\n" +
               "Carrera: " + carrera + "\n" +
               "Título: " + titulo + "\n" +
               "Año Graduación: " + anioGraduacion;
    }
}