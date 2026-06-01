/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.ejemplopobserver;
import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */

public class EjemploPObserver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cafeteria miCafeteria = new Cafeteria();
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n========= MENU PRINCIPAL =========");
            System.out.println("1. Tomar Orden");
            System.out.println("2. Preparar Orden");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese el nombre del cliente: ");
                String nombre = sc.next();
                System.out.print("Ingrese el producto: ");
                String producto = sc.next();
                System.out.print("Ingrese el numero de orden: ");
                int num = sc.nextInt();
                
                // Aquí usamos 'Cliente' para que coincida con el archivo
                miCafeteria.registrar(new Cliente(nombre, num, producto));

            } else if (opcion == 2) {
                System.out.println("Preparando la orden...");
                System.out.print("Ingrese el numero de la orden a preparar: ");
                int listo = sc.nextInt();
                miCafeteria.notificar(listo);

            } else if (opcion == 3) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opcion no valida.");
            }
        }
    }
}