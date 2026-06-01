/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.construccioncasas;

/**
 *
 * @author PROFESIONAL
 */
public class CasaMadera extends Casa {

    @Override
    protected void construirParedes() {
        System.out.println("Se colocaron las paredes de madera");
    }

    @Override
    protected void colocarPuertas() {
        System.out.println("Se colocaron las puertas de madera");
    }

    @Override
    protected void colocarVentanas() {
        System.out.println("Se colocaron las ventanas");
    }
}