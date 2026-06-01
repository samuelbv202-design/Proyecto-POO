/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante extends Usuario {
    private String carrera;
    private int semestre;

    public Estudiante() {
    }

    public Estudiante(String carrera, int semestre) {
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos(); 
        System.out.println("----DATOS ESTUDIANTE----");
        System.out.println("Carrera: " +carrera);
        System.out.println("Semestre: " +semestre);
    }

    @Override
    public String obtenerRol() {
        return "Estudiante de " + carrera;
    }
    
    
}
