/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rep1parcial1;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class REP1PARCIAL1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehiculo vehicu=null;
        Conductor conduct=null;
        int op;
        do{
            System.out.println("MENU DE OPCIONES");
            System.out.println("1.Registrar conductor");
            System.out.println("2.Registrar vehiculo");
            System.out.println("3.Asignar vehiculo al conductor");
            System.out.println("4.Mostrar Datos");
            System.out.println("5.Salir");
            System.out.println("Eliga que opcion desea realizar: ");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    conduct = new Conductor();
                    System.out.println("Ingrese el id del conductor: ");
                    conduct.setIdConductor(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el nombre del conductor: ");
                    conduct.setNombre(sc.nextLine());
                    System.out.println("Ingrese la licencia del conductor: ");
                    conduct.setLicencia(sc.nextLine());break;
                    
                case 2:
                    vehicu = new Vehiculo();
                    System.out.println("Ingrese la placa del vehiculo: ");
                    vehicu.setPlaca(sc.nextLine());
                    System.out.println("Ingrese el modelo del vehiculo: ");
                    vehicu.setModelo(sc.nextLine());
                    System.out.println("Ingrese el anio del vehiculo: ");
                    vehicu.setAnio(sc.nextInt());
                    sc.nextLine();break;
                case 3:
                    if (vehicu!=null && conduct!=null) {
                        conduct.setVehiculoAsignado(vehicu);
                        System.out.println("Vehiculo asignado correctamente");
                    }else{
                        System.out.println("No existen datos del Conductor o Vehiculo");
                    }
                        break;
                case 4:
                    if (conduct!=null) {
                        conduct.mostrarConductor();
                    }else{
                        System.out.println("Debe registrar un conductor primero");
                    }break;
                case 5:break;
                default: 
                    System.out.println("Opcion no valida");
                 
            }
        }while(op!=5);
    }
    
}
