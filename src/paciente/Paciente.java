package paciente;

import java.util.ArrayList;
import enfermedad.Enfermedad;

public class Paciente {
    private int idPaciente;
    private String nombre;
    private String dni;
    private ArrayList<Enfermedad> enfermedades;

    public Paciente(int idPaciente, String nombre, String dni) {
        super();
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.dni = dni;
        this.enfermedades = new ArrayList<>();
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public ArrayList<Enfermedad> getEnfermedades() {
        return enfermedades;
    }

    public void setEnfermedades(ArrayList<Enfermedad> enfermedades) {
        this.enfermedades = enfermedades;
    }

    @Override
    public String toString() {
        return "Paciente [idPaciente=" + idPaciente + ", nombre=" + nombre + ", dni=" + dni 
                + ", enfermedades=" + enfermedades + "]";
    }
}