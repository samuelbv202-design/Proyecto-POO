/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_clase4_poo;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica_Clase4_POO {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n, horasExtras, St = 0;
        String nombre;
        
        System.out.print("Ingrese el numero de empleados: ");
        n = sc.nextInt();
        sc.nextLine();
        
        Empleado[] empleados = new Empleado[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Datos del Empleado " + (i + 1) + " ---");
            System.out.print("Ingrese el nombre: ");
            nombre = sc.nextLine();
            
            System.out.print("Ingrese las horas extras: ");
            horasExtras = sc.nextInt();
            sc.nextLine(); 
            
            empleados[i] = new Empleado(nombre, horasExtras, St);
            
            try {
                empleados[i].calcularSalarioTotal();
                empleados[i].mostrarDatos();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}