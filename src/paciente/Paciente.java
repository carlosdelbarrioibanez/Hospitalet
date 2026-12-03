package paciente;
import java.util.ArrayList;
import enfermedad.Enfermedad;
import boxes.Boxes;
public class Paciente {
	private int idPaciente;
    public Paciente(int idPaciente, String nombre, String dni, ArrayList<Enfermedad> enfermedad) {
		super();
		this.idPaciente = idPaciente;
		this.nombre = nombre;
		this.dni = dni;
		this.enfermedad = enfermedad;
	}
	private String nombre;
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
	public ArrayList<Enfermedad> getEnfermedad() {
		return enfermedad;
	}
	public void setEnfermedad(ArrayList<Enfermedad> enfermedad) {
		this.enfermedad = enfermedad;
	}
	private String dni;
    private ArrayList<Enfermedad> enfermedad;
}
