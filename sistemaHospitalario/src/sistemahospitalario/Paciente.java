/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemahospitalario;

/**
 *
 * @author PROFESIONAL
 */
public class Paciente extends Persona{
    String enfermedad;
    String sintomas; 
    String medicacion;
    int ntutor;

    public Paciente() {
    }

    public Paciente(String enfermedad, String sintomas, String medicacion, int ntutor) {
        this.enfermedad = enfermedad;
        this.sintomas = sintomas;
        this.medicacion = medicacion;
        this.ntutor = ntutor;
    }

    public Paciente(String enfermedad, String sintomas, String medicacion, int ntutor, String nombre, String apellido, String cedula, String direccion, int edad) {
        super(nombre, apellido, cedula, direccion, edad);
        this.enfermedad = enfermedad;
        this.sintomas = sintomas;
        this.medicacion = medicacion;
        this.ntutor = ntutor;
    }

    public String getEnfermedad() {
        return enfermedad;
    }

    public void setEnfermedad(String enfermedad) {
        this.enfermedad = enfermedad;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getMedicacion() {
        return medicacion;
    }

    public void setMedicacion(String medicacion) {
        this.medicacion = medicacion;
    }

    public int getNtutor() {
        return ntutor;
    }

    public void setNtutor(int ntutor) {
        this.ntutor = ntutor;
    }
    
    @Override
    public void mostrarPersona(){
      System.out.println("-------DATOS PACIENTE-------");
        System.out.println("Enfermedad: " + enfermedad);
        System.out.println("Sintomas: " + sintomas);
        System.out.println("Medicacion: " + medicacion);
        System.out.println("Numero del tutor: " + ntutor);
    }
}