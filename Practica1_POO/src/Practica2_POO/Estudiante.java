/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Practica2_POO;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante {
    //Atributos 
    String color;
    int edad,estatura;

    public Estudiante(String color, int edad, int estatura) {
        this.color = color;
        this.edad = edad;
        this.estatura = estatura;
    }

    Estudiante() {
    }
    
    //Metodos
    public void estudiar (){
        System.out.println("El estudiante de color "+ color + " esta estudiando");
    }
     public void deberes (){
        System.out.println("El estudiante de edad "+ edad + " esta haciendo deberes");
    }
      public void escribiendo (){
        System.out.println("El estudiante de estatura "+ estatura + " esta escribiendo");
    }
    
}
