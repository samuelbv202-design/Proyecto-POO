/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionreservas;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class GestionReservas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op,numeroNoches;
        double precioPorNoche;
        String nombreCliente,tipoHabitacion;
        ReservaHotel reserva = new ReservaHotel();
        do{
            System.out.println("---Menu---");
            System.out.println("Ingrese la opcion a realizar");
            System.out.println("Opcion 1: Ingresar los datos del cliente");
            System.out.println("Opcion 2: Calcular el total");
            System.out.println("Opcion 3: Confirmar reserva");
            System.out.println("Opcion 4: Finalizar reserva");
            System.out.println("Opcion 5: Mostrar Datos de la reserva");
            System.out.println("Opcion 6: Salir");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    System.out.println("Ingrese el nombre del cliente");
                    nombreCliente =sc.nextLine();
                    reserva.setNombreCliente(nombreCliente);
                    System.out.println("Ingrese el tipo de habitacion del cliente");
                    tipoHabitacion =sc.nextLine();
                    reserva.setTipoHabitacion(tipoHabitacion);
                    System.out.println("Ingrese el numero de noches");
                    numeroNoches = sc.nextInt();
                    reserva.setNumeroNoches(numeroNoches);
                    System.out.println("Ingrese el precio por noche");
                    precioPorNoche = sc.nextDouble();
                    reserva.setPrecioPorNoche(precioPorNoche);
                    sc.nextLine();break;
                case 2:
                    double total = reserva.calcularTotal();
        System.out.println("El costo total calculado es: $" + total);break;
                case 3:
                    reserva.confirmarReserva();break;
                case 4:
                    reserva.finalizarReserva();break;
                case 5:
                    reserva.mostrarReserva();break;
                case 6:break;
                default:
                    System.out.println("Opcion no valida");
            }
            
        }while(op!=6);
    }
    
}
