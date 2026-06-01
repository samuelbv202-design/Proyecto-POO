/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.pstrategyejemplo;

/**
 *
 * @author PROFESIONAL
 */


import java.util.Scanner;

public class Pstrategyejemplo {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        App miApp = new App();
        
        System.out.println("--- Sistema de Publicacion Multired ---");
        System.out.println("Seleccione una Red Social: 1. Facebook | 2. Instagram | 3. TikTok");
        int opcionRed = leer.nextInt();

        // Aplicando el Patrón Strategy según la elección
        switch (opcionRed) {
            case 1 -> miApp.setEstrategia(new Facebook());
            case 2 -> miApp.setEstrategia(new Instagram());
            case 3 -> miApp.setEstrategia(new TikTok());
            default -> {
                System.out.println("Opcion no valida.");
                return;
            }
        }

        System.out.println("Que desea publicar?: 1. Foto | 2. Video | 3. Cancion");
        int opcionContenido = leer.nextInt();

        // Ejecutando el comportamiento de la estrategia seleccionada
        switch (opcionContenido) {
            case 1 -> miApp.publicarFoto();
            case 2 -> miApp.publicarVideo();
            case 3 -> miApp.publicarCancion(); // Asegúrate de tener este método en App
            default -> System.out.println("Tipo de contenido no soportado.");
        }
        
        leer.close();
    }
}