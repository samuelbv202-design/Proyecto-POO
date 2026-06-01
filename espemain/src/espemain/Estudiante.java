/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espemain;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante extends Persona{
    private String idBanner, semestre, paralelo;
    private int nmatricula;

    public Estudiante() {
    }

    public Estudiante(String idBanner, String semestre, String paralelo, int nmatricula, String cedula, String nombre, String direccion, int edad) {
        super(cedula, nombre, direccion, edad);
        this.idBanner = idBanner;
        this.semestre = semestre;
        this.paralelo = paralelo;
        this.nmatricula = nmatricula;
    }

    public String getIdBanner() {
        return idBanner;
    }

    public void setIdBanner(String idBanner) {
        this.idBanner = idBanner;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getParalelo() {
        return paralelo;
    }

    public void setParalelo(String paralelo) {
        this.paralelo = paralelo;
    }

    public int getNmatricula() {
        return nmatricula;
    }

    public void setNmatricula(int nmatricula) {
        this.nmatricula = nmatricula;
    }
    
    @Override
    public void mostrarPersona(){
        super.mostrarPersona();  
        
        System.out.println("-------DATOS ESTUDIANTE-------");
        System.out.println("ID: " + idBanner);
        System.out.println("Semestre: " + semestre);
        System.out.println("Paralelo: " + paralelo);
        System.out.println("Matricula: " + nmatricula);
    }   
}