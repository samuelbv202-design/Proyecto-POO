/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_clase2_poo;
import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica_Clase2_POO {

   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n, anio;
    String marca, modelo, estado;

    System.out.println("Ingrese el numero de vehiculos que desea matricular: ");
    n = sc.nextInt();
    sc.nextLine();

    Vehiculo[] vehiculo = new Vehiculo[n];
    
    for (int i = 0; i < n; i++) {
        System.out.println("\n--- Datos del vehiculo " + (i + 1) + " ---");
        System.out.print("Marca: ");
        marca = sc.nextLine();
        System.out.print("Modelo: ");
        modelo = sc.nextLine();
        System.out.print("Estado inicial: ");
        estado = sc.nextLine();
        System.out.print("Anio de fabricacion: ");
        anio = sc.nextInt();
        sc.nextLine();

        vehiculo[i] = new Vehiculo(marca, modelo, estado, anio);

        try {
      
            vehiculo[i].revisionVehicular();
            vehiculo[i].matricular(); 
        } catch (Exception e) {
            System.out.println("REVISION FALLIDA: " + e.getMessage());

            vehiculo[i].matricular(); 
        }

        vehiculo[i].mostrarDatos();
    }
    sc.close();
}
}