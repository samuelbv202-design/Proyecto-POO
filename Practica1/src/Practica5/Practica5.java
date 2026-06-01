/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Practica5;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica5 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int num = 0;
        int a=0;
        
        do{
             num+= a;
            System.out.print("Ingrese su numero: ");
        a = sc.nextInt();
        if (a<0) {
                System.out.println("No se permiten numeros negativos:");
            }
            
        } while(num<10);
        System.out.print("La suma es : "+ num);
}
   
}
