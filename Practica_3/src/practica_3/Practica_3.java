/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_3;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
      //opcion1
        
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el apellido: ");
        String apellido = sc.nextLine();
        System.out.println("Ingrese la edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el promedio: ");
         int promedio = sc.nextInt();
         sc.nextLine();
         Estudiante est1 = new Estudiante(nombre, apellido, edad, promedio);
         est1.mostrarDatos();
                 
                 
         //opcion 2     
         Estudiante est2 = new Estudiante();
        System.out.println("Ingrese el nombre: ");
        est2.nombre = sc.nextLine();
        System.out.println("Ingrese el apellido: ");
        est2.apellido = sc.nextLine();
        System.out.println("Ingrese la edad: ");
        est2.edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el promedio: ");
         est2.promedio = sc.nextInt();
         sc.nextLine();
         est2.mostrarDatos();
                        
    }
}
    
