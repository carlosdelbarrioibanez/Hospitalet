package enfermero;
import java.util.ArrayList;
import enfermedad.Enfermedad;
public class Enfermero{


	private int idEnfermero;
    private String nombreEnfermero;
    private ArrayList<Enfermedad> enfermedad;
    
    
	public int getIdEnfermero() {
		return idEnfermero;
	}
	public void setIdEnfermero(int idEnfermero) {
		this.idEnfermero = idEnfermero;
	}
	public String getNombreEnfermero() {
		return nombreEnfermero;
	}
	public void setNombreEnfermero(String nombreEnfermero) {
		this.nombreEnfermero = nombreEnfermero;
	}
	public Enfermero(int idEnfermero, String nombreEnfermero) {
		super();
		this.idEnfermero = idEnfermero;
		this.nombreEnfermero = nombreEnfermero;
	}
}
