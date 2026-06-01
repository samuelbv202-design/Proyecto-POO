/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pobserver;

/**
 *
 * @author PROFESIONAL
 */
import java.util.ArrayList;
import java.util.List;


public class AgenciaNoticias {
    private List<Canal> canales = new ArrayList<>();
    private String notificacion;

    public void suscribir(Canal canal) {
        this.canales.add(canal);
    }

    public void desuscribir(Canal canal) {
        this.canales.remove(canal);
    }

    public void publicarNoticia(String noticia) {
        this.notificacion = noticia;
        notifyChanges();
    }

    private void notifyChanges() {
        for (Canal canal : canales) {
            canal.recibir(notificacion);
        }
    }
}