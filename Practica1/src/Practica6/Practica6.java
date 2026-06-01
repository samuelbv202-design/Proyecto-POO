/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Practica6;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica6 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int x,y,op=0;
      
        do{
           
            System.out.print("Menu de operaciones");
            System.out.print("1.Suma ");
            System.out.print("2.Resta ");
            System.out.print("3.Multiplicacion ");
            System.out.print("4.Division ");
            System.out.print("5.Salir ");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
           switch(op){
               case 1:
        System.out.print("Ingrese su primer numero: ");
        x = sc.nextInt();
        System.out.print("Ingrese su segundo numero: ");
        y = sc.nextInt();
        System.out.print("La suma es: "+(x+y) );break;
        case 2:
        System.out.print("Ingrese su primer numero: ");
        x = sc.nextInt();
        System.out.print("Ingrese su segundo numero: ");
        y = sc.nextInt();
        System.out.print("La resta es: "+(x-y));break;
        case 3:
        System.out.print("Ingrese su primer numero: ");
        x = sc.nextInt();
        System.out.print("Ingrese su segundo numero: ");
        y = sc.nextInt();
        System.out.print("La multiplicacion es: "+(x*y));break;
        case 4:
        System.out.print("Ingrese su primer numero: ");
        x = sc.nextInt();
        System.out.print("Ingrese su segundo numero: ");
        y = sc.nextInt();
       
        if (y <0) {
                System.out.print("No se puede dividir para 0 ");
            }else
                {
                    System.out.print("La Division es: "+(x/y));break;
                }
        case 5: break;
        default: System.out.print("Opcion no valida: ");
                   
           }
        } while(op!=5);
}
}
    
