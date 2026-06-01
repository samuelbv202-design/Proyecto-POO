/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relacionesclases;

import java.util.ArrayList;

/**
 *
 * @author PROFESIONAL
 */
public class Persona {
    //Atributos
    private int cedula,edad;
    private String nombres, expedido;    
    Automovil automovil;
    
    private ArrayList<Automovil> automoviles = new ArrayList<>();
    public Persona(){
        
    }
    public Persona(int cedula, int edad, String nombres, String expedido) {
        this.cedula = cedula;
        this.edad = edad;
        this.nombres = nombres;
        this.expedido = expedido;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getExpedido() {
        return expedido;
    }

    public void setExpedido(String expedido) {
        this.expedido = expedido;
    }

    public Automovil getAutomovil() {
        return automovil;
    }

    public void setAutomovil(Automovil automovil) {
        this.automovil = automovil;
    }
    
        public void mostrarDatos(){
        System.out.println("---DATOS DE LA PERSONA---");
        System.out.println("Nombres: "+nombres);
        System.out.println("Cedula: "+cedula);
        System.out.println("Edad: "+edad);
        System.out.println("Expedido: "+expedido);
            if (automovil!=null) {
                System.out.println("Automoviles asignados");
                //for each
                for(Automovil a: automoviles){
                    a.mostrarDatosa();
                }
  
            }else{
                System.out.println("La persona no tiene asignado vehiculos");
            }
        
    }
        public void agregarAutomovil(){
            automoviles.add(automovil);
        }
    
}
