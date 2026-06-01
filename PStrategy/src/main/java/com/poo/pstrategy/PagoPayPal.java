/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pstrategy;

/**
 *
 * @author PROFESIONAL
 */

public class PagoPayPal implements FormaPago {
    private String email;
    private String password;

    public PagoPayPal(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " usando cuenta de PayPal.");
    }
}