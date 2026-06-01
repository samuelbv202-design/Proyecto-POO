/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_clase1_poo;
import java.util.Scanner;
/**
 *
 * @author PROFESIONAL
 */
public class Practica_Clase1_POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double monto;
        int op;
        String nombre,apellido,tipocuenta;
        Scanner sc = new Scanner(System.in);
        CuentaBancaria cuenta1= new CuentaBancaria();
        do
        {
            System.out.println("------Menu-------");
            System.out.println("Opcion 1: Ingresar Datos del cliente ");
             System.out.println("Opcion 2: Depositar ");
             System.out.println("Opcion 3: Retirar ");
             System.out.println("Opcion 4: Mostrar Datos ");
             System.out.println("Opcion 5: Salir ");
             System.out.println("Ingrese la opcion: ");
              op = sc.nextInt();
              sc.nextLine();
              switch(op){
                  case 1:
         System.out.println("Ingrese el nombre del Cliente: ");
         nombre = sc.nextLine();
        cuenta1.setNombre(nombre);
         System.out.println("Ingrese el apellido del Cliente: ");
        apellido = sc.nextLine();
        cuenta1.setApellido(apellido);
         System.out.println("Ingrese el tipo de cuenta(Ahorros/Corriente): ");
        tipocuenta = sc.nextLine();
        cuenta1.setTipocuenta(tipocuenta);break;
                  case 2:
        System.out.println("Ingrese el monto a depositar: ");
        monto = sc.nextDouble();
        cuenta1.depositar(monto);break;
                  case 3:
    try {
        System.out.println("Ingrese el monto a retirar: ");
        monto = sc.nextDouble();
        cuenta1.retirar(monto);
    } catch (Exception e) {
        System.out.println("Error---" + e.getMessage());
    } finally {
        System.out.println("Saldo final del proceso: " + cuenta1.saldo);
    }
    break;
                  case 4: 
        cuenta1.mostrarDatos();break;
                  case 5: break;
                  default:
                      System.out.println("Opcion no valida!!");
              }
        }while(op!=5);
        sc.close();
    }
    
}
