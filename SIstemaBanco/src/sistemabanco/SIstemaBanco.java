/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemabanco;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class SIstemaBanco {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cliente clientito = null;
        CuentaBancaria cuentita = null;
        int op;
        
        do {
            System.out.println("\n---Menu----");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar cuenta bancaria");
            System.out.println("3. Asignar la cuenta bancaria al cliente");
            System.out.println("4. Mostrar Datos");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch(op) {
                case 1:
                    clientito = new Cliente();
                    System.out.println("Ingrese sus nombres");
                    clientito.setNombre(sc.nextLine());
                    System.out.println("Ingrese la cedula");
                    clientito.setCedula(sc.nextInt());
                    System.out.println("Ingrese la edad");
                    clientito.setEdad(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Cliente registrado con exito");
                    break;
                case 2:
                    cuentita = new CuentaBancaria();
                    System.out.println("Ingrese el numero de cuenta");
                    cuentita.setNumeroCuenta(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el saldo de la cuenta");
                    cuentita.setSaldo(sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Ingrese el tipo de cuenta");
                    cuentita.setTipoCuenta(sc.nextLine());
                    System.out.println("Cuenta registrada con exito");
                    break;
                case 3:
                    if (clientito != null && cuentita != null) {
                        // Asignación directa 1 a 1
                        clientito.setCuentabancaria(cuentita);
                        System.out.println("Cuenta Bancaria asignada correctamente");
                    } else {
                        System.out.println("No existen datos del cliente o la cuenta");
                    }
                    break;
                case 4:
                    if (clientito != null) {
                        clientito.mostrarCliente();
                    } else {
                        System.out.println("Debe registrar un cliente primero");
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida!!");
            }
        } while(op != 5);
    }
}