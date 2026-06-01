/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espemain;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Espemain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Estudiante est1 = new Estudiante();
        Profesor pro1 = new Profesor();
        Scanner sc = new Scanner(System.in);
        int op=0;
        
        do{
            System.out.println("--------MENU------");
            System.out.println("1.Ingrese los datos del estudiante");
            System.out.println("2.Ingrese los datos del profesor");
            System.out.println("3.Mostrar Datos");
            System.out.println("4.Salir");
            System.out.println("Ingrese una opcion: ");
            op=sc.nextInt();
            sc.nextLine();
            
        switch(op){
            
            case 1:
                System.out.println("Ingrese el nombre del estudiante: ");
                est1.setNombre(sc.nextLine());
                System.out.println("Ingrese la cedula del estudiante: ");
                est1.setCedula(sc.nextLine());
                System.out.println("Ingrese la edad del estudiante");
                est1.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion del estudiante");
                est1.setDireccion(sc.nextLine());
                
                 System.out.println("Ingrese el id del estudiante: ");
                est1.setIdBanner(sc.nextLine());
                System.out.println("Ingrese el semestre del estudiante: ");
                est1.setSemestre(sc.nextLine());
                System.out.println("Ingrese el paralelo del estudiante: ");
                est1.setParalelo(sc.nextLine());
                System.out.println("Ingrese la matricula del estudiante: ");
                est1.setNmatricula(sc.nextInt());
                sc.nextLine();
                
                System.out.println("Estudiante ingresado con exito!!");
                
               
                break;
                
            case 2:
                System.out.println("Ingrese el nombre del profesor: ");
                pro1.setNombre(sc.nextLine());
                System.out.println("Ingrese la cedula del profesor: ");
                pro1.setCedula(sc.nextLine());
                System.out.println("Ingrese la edad del profesor");
                pro1.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion del profesor");
                pro1.setDireccion(sc.nextLine());
                
                System.out.println("Ingrese el id del profesor: ");
                pro1.setIdBanner(sc.nextLine());
                System.out.println("Ingrese el curso del profesor: ");
                pro1.setCursos(sc.nextLine());
                System.out.println("Ingrese la especialidad del profesor: ");
                pro1.setEspecialidad(sc.nextLine());
                System.out.println("Ingrese el sueldo del profesor: ");
                pro1.setSueldo(sc.nextInt());
                sc.nextLine();
                
                System.out.println("Profesor ingresado con exito!!");
                break;
                
            case 3:
                
               est1.mostrarPersona();
               pro1.mostrarPersona();
               break;
               
            case 4: 
                System.out.println("Saliendo del programa......");
                 break;
                 default: 
                     System.out.println("Opcion no valida!!");
            }
        }while(op!=4);
    }
    
}