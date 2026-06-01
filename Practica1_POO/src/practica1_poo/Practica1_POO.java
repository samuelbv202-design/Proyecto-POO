/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Practica1_POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Avion avion1 = new Avion();
        //Objeto1
        String color = "Blanco";
        String marca = "Boeing";
        int modelo =2025;
        String tipo = "Comercial";
       
        avion1.despegar();
        avion1.aterrizar();
        avion1.volar();
        
        Avion avion2 = new Avion();
        //Objeto2
        avion1.color = "Blanco";
        avion1.marca = "Shineray";
        avion1.modelo =2022;
        avion1.tipo = " ";
        avion1.despegar();
        avion1.aterrizar();
        avion1.volar();
        
        Avion avion3 = new Avion();
        //Objeto3
        avion1.color = "negro";
        avion1.marca = "Chevrolet";
        avion1.modelo = 2023;
        avion1.tipo = " ";
        avion1.despegar();
        avion1.aterrizar();
        avion1.volar();
    }
    
}
