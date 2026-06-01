/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.pobserver;

/**
 *
 * @author PROFESIONAL
 */

import java.util.Scanner; 

public class PObserver {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // 1. Crear la agencia
        AgenciaNoticias agencia = new AgenciaNoticias();

        // 2. Crear los 3 canales (Asegúrate de tener estas 3 clases creadas)
        Canal c1 = new CanalNoticia1();
        Canal c2 = new CanalNoticia2();
        Canal c3 = new CanalNoticia3(); // Debes crear este archivo igual a los otros

        // 3. Suscribir los 3 canales
        agencia.suscribir(c1);
        agencia.suscribir(c2);
        agencia.suscribir(c3);

        // 4. Interacción con el usuario
        System.out.print("Ingrese la noticia: ");
        String noticiaUsuario = entrada.nextLine(); // Aquí el programa espera a que escribas

        System.out.println("\n--- Difundiendo Noticia a los 3 Canales ---");
        agencia.publicarNoticia(noticiaUsuario);
        
        entrada.close();
    }
}