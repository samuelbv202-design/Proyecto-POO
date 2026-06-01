/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlestudiantes;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class ControlEstudiantes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        Estudiante est = new Estudiante();
        do{
            System.out.println("---Menu----");
            System.out.println("Ingrese la opcion a realizar");
            System.out.println("Opcion 1: Ingresar datos del estudiante");
            System.out.println("Opcion 2: Ingresar el promedio del estudiante");
            System.out.println("Opcion 3: Evaluar el estado del estudiante");
            System.out.println("Opcion 4: Actualizxar promedio del estudiante");
            System.out.println("Opcion 5: Mostrar informacion del estudiante");
            System.out.println("Opcion 6: Salir");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    System.out.println("Ingrese el nombre del estudiante:");
                    est.nombre = sc.nextLine();
                    System.out.println("Ingrese la carrera del estudiante");
                    est.carrera = sc.nextLine();break;
                case 2:
                    System.out.println("Ingrese el promedio del estudiante: ");
                    est.promedio = sc.nextDouble();break;
                case 3:
                    est.evaluarEstado();break;
                case 4:
                    est.actualizarPromedio();break;
                case 5:
                    est.mostrarInformacion();break;
                case 6: break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(op!=6);
        sc.close();
    }
    
}
