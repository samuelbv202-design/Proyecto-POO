/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica2_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Carro {
    //Atributos 
    String color, marca, tipo;
    int modelo;
    //Metodos
    public void Arrancar (){
        System.out.println("El carro de marca"+ marca + "esta arrancando");
    }
     public void Acelerar(){
        System.out.println("El carro de tipo"+ tipo + "esta acelerano");
    }
      public void Frenar (){
        System.out.println("El carro de modelo"+ modelo + "esta frenando");
    }
}
