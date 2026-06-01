/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Practica2_POO;

/**
 *
 * @author PROFESIONAL
 */
public class practica2_poo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          Estudiante estudiante1 = new Estudiante();
          Estudiante estudiante2 = new Estudiante();
          Estudiante estudiante3 = new Estudiante();
        //Objeto1
        estudiante1.color = "Blanco";
        estudiante1.edad = 18;
        estudiante1.estatura = 170;
        estudiante1.deberes();
        estudiante1.escribiendo();
        estudiante1.estudiar();
        
        //Objeto2
        estudiante2.color = "Negro";
        estudiante2.edad = 24;
        estudiante2.estatura = 180;
        estudiante2.deberes();
        estudiante2.escribiendo();
        estudiante2.estudiar();
        
        //Objeto3
        estudiante3.color = "Mestizo";
        estudiante3.edad = 23;
        estudiante3.estatura = 175;
        estudiante3.deberes();
        estudiante3.escribiendo();
        estudiante3.estudiar();
    }
        
    }
    