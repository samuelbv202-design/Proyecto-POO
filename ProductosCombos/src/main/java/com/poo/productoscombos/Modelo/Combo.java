/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.productoscombos.Modelo;

/**
 *
 * @author PROFESIONAL
 */

import java.util.ArrayList;
import java.util.List;

public class Combo {
    private String nombre;
    private List<Producto> lista = new ArrayList<>();

    public Combo(String nombre) { this.nombre = nombre; }
    public void add(Producto p) { lista.add(p); }
    
    public double getPrecioTotal() {
        return lista.stream().mapToDouble(Producto::getPrecio).sum();
    }
    public String getNombre() { return nombre; }
}