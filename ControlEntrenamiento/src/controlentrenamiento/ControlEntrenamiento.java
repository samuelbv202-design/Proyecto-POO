/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlentrenamiento;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class ControlEntrenamiento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        String nombreAtleta,disciplina;
        int pesoMaximo1,pesoMaximo2,pesoMaximo3;
        System.out.println("Cuantos atletas desea ingresar");
        n = sc.nextInt();
        sc.nextLine();
        Atleta[] atletita = new Atleta[n];
        for (int i = 0; i <n; i++) {
            System.out.println("---Ingrese los datos del atleta #"+ (i+1)+"---");
            System.out.println("Ingrese el nombre del atleta");
            nombreAtleta=sc.nextLine();
            System.out.println("Ingrese la disciplina del atleta");
            disciplina = sc.nextLine();
            System.out.println("Ingrese el peso maximo 1");
            pesoMaximo1 = sc.nextInt();
            System.out.println("Ingrese el peso maximo 2");
            pesoMaximo2 = sc.nextInt();
            System.out.println("Ingrese el peso maximo 1");
            pesoMaximo3 = sc.nextInt();
            sc.nextLine();
            
            atletita[i] = new Atleta(nombreAtleta,disciplina,pesoMaximo1,pesoMaximo2,pesoMaximo3);
            atletita[i].calcularTotalLevantado();
            atletita[i].mostrarProgreso();
        }
        
    }
    
}
