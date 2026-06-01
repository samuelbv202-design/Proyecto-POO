/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.controlremoto.Controlador;

import com.poo.controlremoto.Modelo.ConexionMongo;
import com.poo.controlremoto.Modelo.Dispositivo;

/**
 *
 * @author PROFESIONAL
 */
public class ManejadorDispositivos {
    private Dispositivo seleccionado;
    private ConexionMongo mongo = new ConexionMongo();

    public void seleccionar(Dispositivo d) {
        this.seleccionado = d;
        mongo.registrarAccion(d.getNombre(), "CONECTAR");
    }

    public void encender() {
        if (seleccionado != null) {
            seleccionado.encender();
            mongo.registrarAccion(seleccionado.getNombre(), "ENCENDER");
        }
    }

    public void apagar() {
        if (seleccionado != null) {
            seleccionado.apagar();
            mongo.registrarAccion(seleccionado.getNombre(), "APAGAR");
        }
    }
}