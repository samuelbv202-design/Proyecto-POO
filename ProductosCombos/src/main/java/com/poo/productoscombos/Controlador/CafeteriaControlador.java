/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.productoscombos.Controlador;

/**
 *
 * @author PROFESIONAL
 */

import com.poo.productoscombos.Modelo.Combo;
import com.poo.productoscombos.Modelo.ConexionMongo;
import org.bson.Document;

public class CafeteriaControlador {
    private ConexionMongo mongo = new ConexionMongo();

    public void registrarProducto(int id, String nom, double pre) {
        Document doc = new Document("id", id).append("nombre", nom).append("precio", pre);
        mongo.guardar("ProductosSimples", doc);
    }

    public void registrarCombo(Combo c) {
        Document doc = new Document("nombreCombo", c.getNombre()).append("total", c.getPrecioTotal());
        mongo.guardar("CombosRegistrados", doc);
    }

    public void registrarVentaFinal(double total) {
        Document doc = new Document("fecha", new java.util.Date()).append("totalVenta", total);
        mongo.guardar("VentasFinales", doc);
    }
}