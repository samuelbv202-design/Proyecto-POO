/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaces;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Interfaces {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        Cuadrado cua1 = new Cuadrado();
        Circulo cir1 = new Circulo();
        
        System.out.println("Ingrese el lado del cuadrado: ");
        cua1.setLado(sc.nextDouble());
        sc.nextLine();
        System.out.println("El area del cuadrado es: " + cua1.calcularArea());
        cua1.dibujar();
        
        System.out.println("Ingrese el radio del circulo: ");
        cir1.setRadio(sc.nextDouble());
        sc.nextLine();
        System.out.println("El area del circulo es: " + cir1.calcularArea());
        cir1.dibujar();
        
    }
    
}
