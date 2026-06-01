/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.client3;

/**
 *
 * @author PROFESIONAL
 */
public abstract class Persona {
    protected String nombre;
    protected String codigo;

    public Persona(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public abstract void mostrar();
}