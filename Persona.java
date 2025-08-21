import java.util.Date;

public class Persona {
    // Variables privadas
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private Date fechaNacimiento;

    // Constructor Persona
    public Persona(String nombre, String apellidoPaterno, 
                   String apellidoMaterno, Date fechaNacimiento) {
        // Variables de instancia
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Metodos getter
    public String obtenerNombre() {
        return nombre;
    }

    public String obtenerApellidoPaterno() {
        return apellidoPaterno;
    }

    public String obtenerApellidoMaterno() {
        return apellidoMaterno;
    }

    public String obtenerNombreCompleto() {
        return nombre + " " + apellidoPaterno + " " + apellidoMaterno;
    }

    public Date obtenerFechaNacimiento() {
        return fechaNacimiento;
    }
}