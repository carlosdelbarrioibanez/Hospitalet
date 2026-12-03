package boxes;
import java.util.ArrayList;
import enfermero.Enfermero;
import paciente.Paciente;


public class Boxes {
	private int idBoxes;
    private int numeroBox;
    private Paciente paciente;
    public Boxes(int idBoxes, int numeroBox, Paciente paciente, ArrayList<Enfermero> enfermeros) {
		super();
		this.idBoxes = idBoxes;
		this.numeroBox = numeroBox;
		this.paciente = paciente;
		this.enfermeros = enfermeros;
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
	public ArrayList<Enfermero> getEnfermeros() {
		return enfermeros;
	}
	public void setEnfermeros(ArrayList<Enfermero> enfermeros) {
		this.enfermeros = enfermeros;
	}
	private ArrayList<Enfermero> enfermeros;
    
    
}
