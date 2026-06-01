/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espe.ca.i;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class ESPECAI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Profesor prof= new Profesor();
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        int op;
     
        do{
                            

        System.out.println("---BIENVENIDOS A MI ESPE---");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Registrar Profesor");
        System.out.println("3.Investigar");
        System.out.println("4.Mostrar Datos Estudiante");
        System.out.println("5.Mostrar Datos Profesor");
        System.out.println("6.Iniciar Sesion");
        System.out.println("7.Salir");
        op= sc.nextInt();
        sc.nextLine();
        switch(op){
            case 1:
                int n;
                System.out.println("Cuantos estudiantes desea ingresar");
                n = sc.nextInt();
                sc.nextLine();
                
                for (int i = 0; i <n; i++) {
                Estudiante est= new Estudiante();
                System.out.println("---Ingrese Datos del "+(i+1)+" Estudiante---");
                System.out.println("Ingrese cedula: ");
                est.setCedula(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese el nombre");
                est.setNombre(sc.nextLine());
                System.out.println("Ingrese la edad");
                est.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion");
                est.setDireccion(sc.nextLine());
                System.out.println("Ingrese # de matricula");
                est.setMatricula(sc.nextLine());
                System.out.println("Ingrese el semestre");
                est.setSemestre(sc.nextLine());
                estudiantes.add(est);
                }
                break;
            case 2:
                System.out.println("---Ingrese Datos del Profesor---");
                System.out.println("Ingrese cedula: ");
                prof.setCedula(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese el nombre");
                prof.setNombre(sc.nextLine());
                System.out.println("Ingrese la edad");
                prof.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion");
                prof.setDireccion(sc.nextLine());
                System.out.println("Ingrese el departamento");
                prof.setDepartamento(sc.nextLine());
                System.out.println("Ingrese la dedicacion");
                prof.setDedicacion(sc.nextLine());
                break;
            case 3:
                
                for (Estudiante a: estudiantes) {
                    System.out.println("Estudiante");
                a.investigar();
            }
                prof.investigar();break;
                
            case 4:
                for (Estudiante a: estudiantes) {
                a.mostrarDatos();
            }break;
            case 5:
            prof.mostrarDatos();break;
              
            case 6:
                for (Estudiante a: estudiantes) {
                a.iniciarSesion();
            }
                prof.iniciarSesion();break;
            case 7:
                break;
                
        }
       
        
        }while(op!=7);
        
    }
    
}
