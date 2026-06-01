/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep3parcial1;

import java.util.ArrayList;

/**
 *
 * @author PROFESIONAL
 */
public class Persona {
    private int cedula,edad;
    private String nombres;    
    Avion avi;
    private ArrayList<Avion> aviones = new ArrayList<>();

    public Persona() {
    }

    public Persona(int cedula, int edad, String nombres) {
        this.cedula = cedula;
        this.edad = edad;
        this.nombres = nombres;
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

    public Avion getAvi() {
        return avi;
    }

    public void setAvi(Avion avi) {
        this.avi = avi;
    }

    
    public void mostrarPersona(){
        System.out.println("---DATOS DE LA PERSONA---");
        System.out.println("Cedula: "+cedula);
        System.out.println("Edad: "+edad);
        System.out.println("Nombres: "+nombres);
        if(avi!=null){
            System.out.println("Avion asignado con exito");
            for (Avion a: aviones) {
                a.mostrarAvion();
            }
        }else{
            System.out.println("Debe asignar aviones");
        }
}
    public void agregarAvion() throws Exception{
        if (avi.getNumero()<0) {
            throw new Exception("No puede ingresar numeros negativos");
        }else{
            aviones.add(avi);
        }
    }
   
}
