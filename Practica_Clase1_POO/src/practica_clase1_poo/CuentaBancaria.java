/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_clase1_poo;

/**
 *
 * @author PROFESIONAL
 */
public class CuentaBancaria {
    //Atributos
    String nombre, apellido,tipocuenta;
    double saldo;

    public CuentaBancaria(String nombre, String apellido, String tipocuenta, double saldo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipocuenta = tipocuenta;
        this.saldo = saldo;
    }

    public CuentaBancaria() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTipocuenta() {
        return tipocuenta;
    }

    public void setTipocuenta(String tipocuenta) {
        this.tipocuenta = tipocuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    
    //Metodos
    public void depositar(double monto){
        
        saldo = saldo + monto;
        System.out.println("Deposito exitoso.el nuevo saldo es: " + saldo );
    }
    public void retirar(double monto) throws Exception {
    if (monto <= saldo) {
        saldo = saldo - monto;
        System.out.println("Retiro exitoso. El nuevo saldo es: " + saldo);
    } else {
        
        throw new Exception("Saldo insuficiente en la cuenta.");
    }
}
    public void mostrarDatos(){
        System.out.println("----INFORMACION DEL CLIENTE----");
        System.out.println("Titular: " + nombre + " " + apellido);
        System.out.println("Tipo de cuenta: " + tipocuenta);
        System.out.println("Saldo Actual: $"+ saldo);
    }
}
