/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espe.ca.i;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante extends Persona implements IMiESPE{
    private String matricula,semestre;

    public Estudiante() {
    }

    
    public Estudiante(String matricula, String semestre) {
        this.matricula = matricula;
        this.semestre = semestre;
    }
    

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Matricula: "+matricula);
        System.out.println("Semestre: "+semestre);
    }
    
    @Override
    public void investigar() {
        System.out.println("Estudiante Investigando...");
    }

    @Override
    public void iniciarSesion() {
        System.out.println("Estudiante ha iniciado sesion!");
    }
    public void matricular(){
        System.out.println("Estudiante matriculado!!");
    }
}
