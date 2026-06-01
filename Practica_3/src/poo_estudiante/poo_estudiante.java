/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo_estudiante;
import java.util.Scanner;
import practica_3.Estudiante;

/**
 *
 * @author PROFESIONAL
 */
public class poo_estudiante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos estudiantes deseas ingresar: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        Estudiante[] estudiante = new Estudiante[n];
        
        for (int i = 0; i < n; i++) {
        System.out.println("Ingrese los datos del estudiante " + (i+1));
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
         
         estudiante[i]= new Estudiante(nombre, apellido, edad, promedio);
        }       
        System.out.println("Lista de Estudiantes: ");
        for(Estudiante p: estudiante){
            p.mostrarDatos();
        }
        sc.close();
    }
}
