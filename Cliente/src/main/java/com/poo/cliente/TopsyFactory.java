/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.cliente;

/**
 *
 * @author PROFESIONAL
 */

public class TopsyFactory implements AbstractFactory {

    @Override
    public PaletaHelado crearPaletaHelado() {
        return new PaletaTopsy();
    }

    @Override
    public Milkshake crearMilkshake() {
        return new MilkshakeTopsy();
    }
}