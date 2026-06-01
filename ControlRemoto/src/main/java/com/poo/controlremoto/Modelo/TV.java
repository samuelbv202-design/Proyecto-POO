/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.controlremoto.Modelo;

/**
 *
 * @author PROFESIONAL
 */

public class TV implements Dispositivo {
    @Override public void encender() { System.out.println("TV: Encendida"); }
    @Override public void apagar() { System.out.println("TV: Apagada"); }
    @Override public String getNombre() { return "TV"; }
}