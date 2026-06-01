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

public class Orden {
    private List<Producto> items = new ArrayList<>();

    public void agregarItem(Producto p) { items.add(p); }
    
    public double calcularGranTotal() {
        return items.stream().mapToDouble(Producto::getPrecio).sum();
    }
    
    public void vaciarOrden() { items.clear(); }
}
