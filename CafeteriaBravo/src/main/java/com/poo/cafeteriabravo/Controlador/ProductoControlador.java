/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.cafeteriabravo.Controlador;

/**
 *
 * @author PROFESIONAL
 */

import com.poo.cafeteriabravo.Modelo.ConexionMongo;
import com.poo.cafeteriabravo.Modelo.Producto;

public class ProductoControlador {
    private ConexionMongo mongo = new ConexionMongo();

    public void crearProducto(int id, String nom, double pre) {
        Producto nuevo = new Producto(id, nom, pre);
        mongo.insertar(nuevo);
    }
}