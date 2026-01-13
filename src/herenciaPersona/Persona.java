package herenciaPersona;

public class Persona {
    private String cedula;
    private String nombre;

    public Persona(String cedula, String nombre){
        this.cedula = cedula;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Cédula: " + cedula + "\nNombre: " + nombre + "\n";
    }
}