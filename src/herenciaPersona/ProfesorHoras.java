package herenciaPersona;

public class ProfesorHoras extends Profesor {
    private int horas;

    public ProfesorHoras(String cedula, String nombre, String especialidad, int horas) {
        super(cedula, nombre, especialidad);
        this.horas = horas;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    @Override
    public String toString() {
        return "Profesor por horas\n" + super.toString() + "Horas: " + horas + "\n";
    }
}