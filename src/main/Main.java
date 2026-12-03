package main;
import boxes.Boxes;
import doctor.Doctor;
import enfermedad.Enfermedad;
import enfermero.Enfermero;
import especialidad.Especialidades;
import paciente.Paciente;




public class Main {

    public static void main(String[] args) {
        // Especialidades y doctores
        Especialidades esp1 = new Especialidades(1, "Traumatología");
        Doctor doc1 = new Doctor(1, "Elena Gómez", "28-99412");
        // Inicializar lista de especialidades y añadir
        java.util.ArrayList<especialidad.Especialidades> listaEsp = new java.util.ArrayList<>();
        listaEsp.add(esp1);
        // Asignar la lista al doctor (requiere setEspecialidad, que falta en tu clase Doctor)
        // doc1.setEspecialidad(listaEsp); // Descomenta si implementas este método

        // Enfermeros y Enfermedades
        Enfermero enf1 = new Enfermero(1, "Marcos Ruiz");
        Enfermedad enf = new Enfermedad(1, "Fractura de radio");
        // Si tienes relación entre enfermedad y enfermero, añádela aquí según tu constructor

        // Pacientes
        java.util.ArrayList<enfermedad.Enfermedad> listaEnf = new java.util.ArrayList<>();
        listaEnf.add(enf);
        Paciente pac1 = new Paciente(1, "Lucía Fernández", "48592011X", listaEnf);

        // Boxes
        java.util.ArrayList<enfermero.Enfermero> listaEnfermeros = new java.util.ArrayList<>();
        listaEnfermeros.add(enf1);
        Boxes box1 = new Boxes(1, 12, pac1, listaEnfermeros);
        box1.setPaciente(pac1);
        // box1.getDoctores().add(doc1); // No existe método ni atributo para doctores en Boxes
        box1.getEnfermeros().add(enf1);

        System.out.println(box1);
    }
}