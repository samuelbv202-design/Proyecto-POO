/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.construccioncasas;

/**
 *
 * @author PROFESIONAL
 */

public abstract class Casa {

    // TEMPLATE METHOD
    public final void construirCasa() {
        construirCimientos();
        construirColumnas();
        construirParedes();
        colocarPuertas();
        colocarVentanas();
    }

    // Métodos comunes
    protected void construirCimientos() {
        System.out.println("Se construyeron los cimientos");
    }

    protected void construirColumnas() {
        System.out.println("Se construyeron las columnas");
    }

    // Métodos variables
    protected abstract void construirParedes();
    protected abstract void colocarPuertas();
    protected abstract void colocarVentanas();
}