package herenciaPersona;

import java.util.ArrayList;
import java.util.List;

public class AlumnoMagister extends Alumno {
    private String tesis;
    public AlumnoMagister(String cedula, String nombre, String universidad, String tesis) {
        super(cedula, nombre, universidad);
        this.tesis = tesis;

    }
    public String getTesis() {
        return tesis;
    }
    public void setTesis(String tesis) {
        this.tesis = tesis;
    }

    @Override
    public String toString() {
        return "Alumno Magister\n" + super.toString() + "Tesis: " + tesis + "\n";
    }
}
