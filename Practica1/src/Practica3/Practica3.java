/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Practica3;
import java.util.Scanner;
/**
 *
 * @author PROFESIONAL
 */
public class Practica3 {
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         int n;
         System.out.println("Ingrese la cantidad que desea sumar: ");
         n =sc.nextInt();
         int[] vector = new int[n];
         for (int i = 0; i < 10; i++) {
                System.out.print("Ingrese numero " + (i+1)+":"); 
                vector[i] = sc.nextInt();
         }
    
     }
}

