/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.cliente;

/**
 *
 * @author PROFESIONAL
 */
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AbstractFactory factory;

        System.out.println("Seleccione la fabrica:");
        System.out.println("1. Topsy");
        System.out.println("2. Pinguino");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            factory = new TopsyFactory();
        } else if (opcion == 2) {
            factory = new PinguinoFactory();
        } else {
            System.out.println("Opcion invalida");
            return;
        }

        factory.crearPaletaHelado();
        factory.crearMilkshake();
    }
}