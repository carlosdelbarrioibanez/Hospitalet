package doctor;

import java.util.ArrayList;
import especialidad.Especialidades;
public class Doctor {
	private int idDoctor;
    private String nombre;
    private String ncolegiado;
    private ArrayList<Especialidades> especialidad;
    
    
    
    
	public Doctor(int idDoctor, String nombre, String ncolegiado) {
		super();
		this.idDoctor = idDoctor;
		this.nombre = nombre;
		this.ncolegiado = ncolegiado;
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
	
	
	
	
}
