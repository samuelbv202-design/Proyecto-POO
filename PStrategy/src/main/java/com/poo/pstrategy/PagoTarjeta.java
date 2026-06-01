/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.pstrategy;

/**
 *
 * @author PROFESIONAL
 */
public class PagoTarjeta implements FormaPago {
    private String nombreTitular;
    private String numeroTarjeta;
    private String cvv;
    private String fechaExpiracion;

    public PagoTarjeta(String nombre, String numero, String cvv, String fecha) {
        this.nombreTitular = nombre;
        this.numeroTarjeta = numero;
        this.cvv = cvv;
        this.fechaExpiracion = fecha;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " usando Tarjeta de Credito/Debito.");
    }
}