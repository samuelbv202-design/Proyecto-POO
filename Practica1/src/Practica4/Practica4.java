/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Practica4;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Practica4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int edad;
        
        do{
            System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        if (edad <0 || edad >110) {
                System.out.println("Edad en el rango no permitido");
            }
        } while(edad <0 || edad >110);
        
            if (edad >=18) {
                System.out.println("Mayor de edad:");
            }else
                {
                    System.out.println("Menor de Edad:");
                }
        }
        }
    
    
