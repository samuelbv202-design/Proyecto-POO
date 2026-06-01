/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica1_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Avion {
    //Atributos 
    String color, marca, tipo;
    int modelo;

    public Avion(String color, String marca, String tipo, int modelo) {
        this.color = color;
        this.marca = marca;
        this.tipo = tipo;
        this.modelo = modelo;
    }

    Avion() {
    }

    //Metodos
    public void despegar (){
        System.out.println("El avion de marca"+ marca + "esta despegando");
    }
     public void volar (){
        System.out.println("El avion de tipo"+ tipo + "esta volando");
    }
      public void aterrizar (){
        System.out.println("El avion de modelo"+ modelo + "acaba de aterrizxar");
    }
}
