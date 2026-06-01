/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pobserver;

/**
 *
 * @author PROFESIONAL
 */

public class CanalNoticia1 implements Canal {
    @Override
    public void recibir(String noticia) {
        System.out.println("Canal 1 recibiendo primicia: " + noticia);
    }
}
