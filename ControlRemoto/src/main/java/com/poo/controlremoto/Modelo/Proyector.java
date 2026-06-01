/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.controlremoto.Modelo;

/**
 *
 * @author PROFESIONAL
 */

public class Proyector implements Dispositivo {
    @Override public void encender() { System.out.println("Proyector: Lámpara ON"); }
    @Override public void apagar() { System.out.println("Proyector: Lámpara OFF"); }
    @Override public String getNombre() { return "Proyector"; }
}