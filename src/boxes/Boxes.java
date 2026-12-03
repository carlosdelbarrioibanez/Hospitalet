package boxes;

import java.util.ArrayList;
import doctor.Doctor;
import enfermero.Enfermero;
import paciente.Paciente;

public class Boxes {
    private int idBoxes;
    private int numeroBox;
    private Paciente paciente;
    private ArrayList<Doctor> doctores;
    private ArrayList<Enfermero> enfermeros;

    public Boxes(int idBoxes, int numeroBox) {
        super();
        this.idBoxes = idBoxes;
        this.numeroBox = numeroBox;
        this.doctores = new ArrayList<>();
        this.enfermeros = new ArrayList<>();
    }

    public int getIdBoxes() {
        return idBoxes;
    }

    public void setIdBoxes(int idBoxes) {
        this.idBoxes = idBoxes;
    }

    public int getNumeroBox() {
        return numeroBox;
    }

    public void setNumeroBox(int numeroBox) {
        this.numeroBox = numeroBox;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public ArrayList<Doctor> getDoctores() {
        return doctores;
    }

    public void setDoctores(ArrayList<Doctor> doctores) {
        this.doctores = doctores;
    }

    public ArrayList<Enfermero> getEnfermeros() {
        return enfermeros;
    }

    public void setEnfermeros(ArrayList<Enfermero> enfermeros) {
        this.enfermeros = enfermeros;
    }

    @Override
    public String toString() {
        return "Boxes [idBoxes=" + idBoxes + ", numeroBox=" + numeroBox + ", paciente=" + paciente
                + ", doctores=" + doctores + ", enfermeros=" + enfermeros + "]";
    }
}