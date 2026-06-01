/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nombre,apellido,sexo;
        int edad;
        double promedio;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingresa tu apellido: ");
        apellido = sc.nextLine();
        System.out.println("Ingresa tu edad: ");
        edad = sc.nextInt();
        System.out.println("Ingresa tu promedio: ");
        promedio = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingresa tu sexo: M/F ");
        sexo = sc.nextLine();
        
     
    }
    
}
