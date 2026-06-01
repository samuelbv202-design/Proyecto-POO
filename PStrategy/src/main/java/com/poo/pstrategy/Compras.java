/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pstrategy;

/**
 *
 * @author PROFESIONAL
 */

public class Compras {
    private FormaPago formaPago;

    // El método setFormaPago permite cambiar la estrategia en tiempo de ejecución
    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public void realizarPago(double monto) {
        if (formaPago == null) {
            System.out.println("Por favor, seleccione una forma de pago primero.");
        } else {
            formaPago.pagar(monto);
        }
    }
}