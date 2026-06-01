/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.pstrategy;

/**
 *
 * @author PROFESIONAL
 */

 import java.util.Scanner;

public class PStrategy {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Compras carrito = new Compras();

        System.out.print("Ingrese el valor de la compra: ");
        double monto = leer.nextDouble();
        leer.nextLine(); 

        System.out.println("\nSeleccione tipo de pago:");
        System.out.println("1: Tarjeta");
        System.out.println("2: PayPal");
        System.out.println("3: Transferencia");
        System.out.print("Opcion: ");
        int opcion = leer.nextInt();
        leer.nextLine(); 

        if (opcion == 1) {
            System.out.print("Nombre titular: "); String nom = leer.nextLine();
            System.out.print("Numero tarjeta: "); String num = leer.nextLine();
            System.out.print("CCV: "); String cvv = leer.nextLine();
            System.out.print("Fecha (MM/AA): "); String fec = leer.nextLine();
            carrito.setFormaPago(new PagoTarjeta(nom, num, cvv, fec));

        } else if (opcion == 2) {
            System.out.print("Email: "); String email = leer.nextLine();
            System.out.print("Password: "); String pass = leer.nextLine();
            carrito.setFormaPago(new PagoPayPal(email, pass));

        } else if (opcion == 3) {
            // NUEVA OPCIÓN: TRANSFERENCIA
            System.out.print("Nombre del ordenante: "); 
            String nombre = leer.nextLine();
            System.out.print("Nombre del Banco: "); 
            String banco = leer.nextLine();
            System.out.print("Numero de comprobante: "); 
            String comprobante = leer.nextLine();
            
            // Usamos el constructor de la nueva clase
            carrito.setFormaPago(new PagoTransferencia(nombre, banco, comprobante));

        } else {
            System.out.println("Opcion invalida");
            return;
        }

        carrito.realizarPago(monto);
    }
}