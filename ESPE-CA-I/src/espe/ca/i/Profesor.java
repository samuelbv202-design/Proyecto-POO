/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espe.ca.i;

/**
 *
 * @author PROFESIONAL
 */
public class Profesor extends Persona implements IMiESPE{
    private String departamento,dedicacion;

    public Profesor() {
    }

    public Profesor(String departamento, String dedicacion) {
        this.departamento = departamento;
        this.dedicacion = dedicacion;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDedicacion() {
        return dedicacion;
    }

    public void setDedicacion(String dedicacion) {
        this.dedicacion = dedicacion;
    }
    
    
    

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Departamento: "+departamento);
        System.out.println("Dedicacion: "+dedicacion);
    }
    
    @Override
    public void investigar() {
         System.out.println("Profesor Investigando...");
    }

    @Override
    public void iniciarSesion() {
         System.out.println("Profesor ha iniciado sesion!");
    }
    
    public void impartirClases(){
        System.out.println("Profesor imparte clases...");
    }
}
