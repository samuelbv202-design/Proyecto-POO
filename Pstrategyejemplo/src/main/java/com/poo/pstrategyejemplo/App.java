/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pstrategyejemplo;

/**
 *
 * @author PROFESIONAL
 */
public class App {
    private RedSocial estrategia;

    public void setEstrategia(RedSocial estrategia) {
        this.estrategia = estrategia;
    }

    public void publicarFoto() {
        if (estrategia != null) {
            estrategia.conectar();
            System.out.println("Accion: Publicando una FOTO...");
        }
    }

    public void publicarVideo() {
        if (estrategia != null) {
            estrategia.conectar();
            System.out.println("Accion: Subiendo un VIDEO...");
        }
    }

    public void publicarCancion() {
        if (estrategia != null) {
            estrategia.conectar();
            System.out.println("Accion: Compartiendo una CANCION...");
        }
    }
}