/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.client3;

/**
 *
 * @author PROFESIONAL
 */

public class Estudiante extends Persona {

    public Estudiante(String nombre, String codigo) {
        super(nombre, codigo);
    }

    @Override
    public void mostrar() {
        System.out.println("Estudiante: " + nombre);
    }
}
