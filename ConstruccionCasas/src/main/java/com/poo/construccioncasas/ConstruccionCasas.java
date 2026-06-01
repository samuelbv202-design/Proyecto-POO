/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.construccioncasas;

/**
 *
 * @author PROFESIONAL
 */

import java.util.Scanner;

public class ConstruccionCasas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Casa casa;

        System.out.println("Que tipo de casa desea construir?");
        System.out.println("1. Casa de madera");
        System.out.println("2. Casa de ladrillo");
        System.out.print("Seleccione una opcion: ");

        int opcion = sc.nextInt();

        if (opcion == 1) {
            casa = new CasaMadera();
        } else if (opcion == 2) {
            casa = new CasaLadrillo();
        } else {
            System.out.println("Opcion invalida");
            return;
        }

        System.out.println("\nIniciando construccion...\n");
        casa.construirCasa();
    }
}