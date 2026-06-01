/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_clase3_poo;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica_Clase3_POO {

    /**
     * @param args the command line arguments
     */
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n, paginas;
    String titulo, autor;

    System.out.print("Ingrese el numero de libros a gestionar: ");
    n = sc.nextInt();
    sc.nextLine();

    Libro[] libros = new Libro[n];

    for (int i = 0; i < n; i++) {
        System.out.println("\n---- Datos del libro " + (i + 1) + " ----");
        System.out.print("Titulo: ");
        titulo = sc.nextLine();
        System.out.print("Autor: ");
        autor = sc.nextLine();
        System.out.print("Numero de paginas: ");
        paginas = sc.nextInt();
        sc.nextLine();

        libros[i] = new Libro(titulo, autor, paginas);

        try {
            libros[i].prestar();
            
            libros[i].devolver();
        } catch (Exception e) {
            System.out.println("SISTEMA DE BIBLIOTECA: " + e.getMessage());
        }

        libros[i].mostrarInfo();
    }
    sc.close();
}
    
}
