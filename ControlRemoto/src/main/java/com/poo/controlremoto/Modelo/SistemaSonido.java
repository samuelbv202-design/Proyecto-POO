/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.controlremoto.Modelo;

/**
 *
 * @author PROFESIONAL
 */

public class SistemaSonido implements Dispositivo {
    @Override public void encender() { System.out.println("Audio: Sistema Activo"); }
    @Override public void apagar() { System.out.println("Audio: Standby"); }
    @Override public String getNombre() { return "Barra de Sonido"; }
}