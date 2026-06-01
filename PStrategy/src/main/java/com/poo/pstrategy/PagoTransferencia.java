/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pstrategy;

/**
 *
 * @author PROFESIONAL
 */

public class PagoTransferencia implements FormaPago {
    private String nombre;
    private String banco;
    private String numComprobante;

    // Constructor: Recibe los datos y los asigna a los atributos
    public PagoTransferencia(String nombre, String banco, String numComprobante) {
        this.nombre = nombre;
        this.banco = banco;
        this.numComprobante = numComprobante;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " mediante Transferencia Bancaria.");
        System.out.println("Banco: " + banco + " | Comprobante: " + numComprobante);
    }
}