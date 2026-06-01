/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep3parcial1;

/**
 *
 * @author PROFESIONAL
 */
public class Avion {
        private String modelo,color;
        private int numero;

    public Avion() {
    }

    public Avion(String modelo, String color, int numero) {
        this.modelo = modelo;
        this.color = color;
        this.numero = numero;
    }

    

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    
    public void mostrarAvion(){
        System.out.println("---DATOS DEL AVION---");
        System.out.println("Modelo:"+modelo);
        System.out.println("Color:"+color);
        System.out.println("Numero: "+numero);
    }    

}
