package herenciaPersona;

public class Alumno extends Persona{
    public String universidad;

    public Alumno(String cedula, String nombre, String universidad){
        super(cedula,nombre);
        this.universidad = universidad;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    @Override
    public String toString() {
        return super.toString() + "Universidad: " + universidad + "\n";
    }
}