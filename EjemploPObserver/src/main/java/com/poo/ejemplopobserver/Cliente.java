/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.ejemplopobserver;

/**
 *
 * @author PROFESIONAL
 */

public class Cliente implements IReceptorPedido {
    private String nombre;
    private int numeroPedido;
    private String producto;

    public Cliente(String nombre, int numero, String producto) {
        this.nombre = nombre;
        this.numeroPedido = numero;
        this.producto = producto;
    }

    @Override
    public void actualizar(int numeroListo) {
        if (this.numeroPedido == numeroListo) {
            System.out.println(nombre + " su orden # " + numeroPedido + " de " + producto + " esta lista, pasar a retirar");
        }
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }
}