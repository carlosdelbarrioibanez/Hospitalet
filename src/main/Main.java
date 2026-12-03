package main;

import boxes.Boxes;
import doctor.Doctor;
import enfermedad.Enfermedad;
import enfermero.Enfermero;
import especialidad.Especialidades;
import paciente.Paciente;

public class Main {

    public static void main(String[] args) {
        // 1. Especialidades y doctores
        Especialidades esp1 = new Especialidades(1, "Traumatología");
        Doctor doc1 = new Doctor(1, "Elena Gómez", "28-99412");
        doc1.getEspecialidades().add(esp1);

        // 2. Enfermeros y Enfermedades
        Enfermero enf1 = new Enfermero(1, "Marcos Ruiz");
        Enfermedad enf = new Enfermedad(1, "Fractura de radio");

        // 3. Pacientes
        Paciente pac1 = new Paciente(1, "Lucía Fernández", "48592011X");
        pac1.getEnfermedades().add(enf);

        // 4. Boxes
        Boxes box1 = new Boxes(1, 12);
        box1.setPaciente(pac1);
        box1.getDoctores().add(doc1);
        box1.getEnfermeros().add(enf1);

        // 5. Mostrar resultado completo
        System.out.println(box1);
    }
}