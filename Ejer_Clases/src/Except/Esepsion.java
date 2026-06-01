/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Except;

/**
 *
 * @author PROFESIONAL
 */
public class Esepsion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int vector[]= {2,5,7,8};
        
        try{
            System.out.println(vector[5]);
       }catch(Exception e){
           System.out.println("No existe el vector 5");
       }finally{
           System.out.println("Programa ejecutado! ");
       }
       
        try{
           int resultado = 5/0;
       }catch(Exception e){
           System.out.println("No puede dividir para 0");
       }finally{
           System.out.println("Programa ejecutado! ");
       }
    }
    
}

