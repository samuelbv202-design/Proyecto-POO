/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.ejemplopobserver;

/**
 *
 * @author PROFESIONAL
 */

import java.util.ArrayList;
import java.util.List;

public class Cafeteria {
    private List<IReceptorPedido> observadores = new ArrayList<>();

    public void registrar(IReceptorPedido o) {
        observadores.add(o);
    }

    public void notificar(int numero) {
        for (int i = 0; i < observadores.size(); i++) {
            observadores.get(i).actualizar(numero);
        }
        
        // Esto elimina de la lista al cliente que ya recibió su pedido
        observadores.removeIf(o -> o instanceof Cliente && ((Cliente)o).getNumeroPedido() == numero);
    }
}