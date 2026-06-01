/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espemain;

/**
 *
 * @author PROFESIONAL
 */
public class Profesor extends Persona{
    private String idBanner, cursos, especialidad;
    private int sueldo;

    public Profesor() {
    }

    
    public Profesor(String idBanner, String cursos, String especialidad, int sueldo) {
        this.idBanner = idBanner;
        this.cursos = cursos;
        this.especialidad = especialidad;
        this.sueldo = sueldo;
    }

    public Profesor(String idBanner, String cursos, String especialidad, int sueldo, String cedula, String nombre, String direccion, int edad) {
        super(cedula, nombre, direccion, edad);
        this.idBanner = idBanner;
        this.cursos = cursos;
        this.especialidad = especialidad;
        this.sueldo = sueldo;
    }

    public String getIdBanner() {
        return idBanner;
    }

    public void setIdBanner(String idBanner) {
        this.idBanner = idBanner;
    }

    public String getCursos() {
        return cursos;
    }

    public void setCursos(String cursos) {
        this.cursos = cursos;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }
    
    @Override
    public void mostrarPersona(){
        super.mostrarPersona();
        
        System.out.println("-------DATOS PROFESOE-------");
        System.out.println("ID: " + idBanner);
        System.out.println("Cursos: " + cursos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Sueldo: " + sueldo);
    }
}