/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.principal;

/**
 *
 * @author PROFESIONAL
 */
public class Persona implements Empleado {

    private String rol;
    private String nombre;

    public Persona(String rol, String nombre) {
        this.rol = rol;
        this.nombre = nombre;
    }

    @Override
    public void mostrar() {
        System.out.println("- " + rol + ": " + nombre);
    }
}