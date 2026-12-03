package doctor;

import java.util.ArrayList;
import especialidad.Especialidades;

public class Doctor {
    private int idDoctor;
    private String nombre;
    private String ncolegiado;
    private ArrayList<Especialidades> especialidades;

    public Doctor(int idDoctor, String nombre, String ncolegiado) {
        super();
        this.idDoctor = idDoctor;
        this.nombre = nombre;
        this.ncolegiado = ncolegiado;
        this.especialidades = new ArrayList<>(); // Inicializado para evitar NullPointerException
    }

    public int getIdDoctor() {
        return idDoctor;
    }

    public void setIdDoctor(int idDoctor) {
        this.idDoctor = idDoctor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNcolegiado() {
        return ncolegiado;
    }

    public void setNcolegiado(String ncolegiado) {
        this.ncolegiado = ncolegiado;
    }

    public ArrayList<Especialidades> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(ArrayList<Especialidades> especialidades) {
        this.especialidades = especialidades;
    }

    @Override
    public String toString() {
        return "Doctor [idDoctor=" + idDoctor + ", nombre=" + nombre + ", ncolegiado=" + ncolegiado
                + ", especialidades=" + especialidades + "]";
    }
}
