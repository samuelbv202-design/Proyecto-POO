/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabanco;

/**
 *
 * @author PROFESIONAL
 */
public class Cliente {
    //Atributos
    private String nombre;
    private int cedula, edad;
    private CuentaBancaria cuentabancaria; // Relación 1 a 1

    public Cliente() {
    }

    public Cliente(String nombre, int cedula, int edad) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public CuentaBancaria getCuentabancaria() {
        return cuentabancaria;
    }

    public void setCuentabancaria(CuentaBancaria cuentabancaria) {
        this.cuentabancaria = cuentabancaria;
    }

    public void mostrarCliente(){
        System.out.println("---DATOS DEL CLIENTE---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Edad: " + edad);
        
        if (cuentabancaria != null) {
            System.out.println("Cuenta Bancaria asignada:");
            // Llamamos al método mostrar de la única cuenta
            cuentabancaria.mostrarCuenta();
        } else {
            System.out.println("La persona no tiene cuenta bancaria");
        }
    }
}