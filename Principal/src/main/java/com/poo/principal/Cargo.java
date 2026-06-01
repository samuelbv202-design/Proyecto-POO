/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.principal;

import java.util.ArrayList;
import java.util.List;

public class Cargo implements Empleado {

    private String cargo;
    private String nombre;
    private List<Empleado> subordinados;

    public Cargo(String cargo, String nombre) {
        this.cargo = cargo;
        this.nombre = nombre;
        subordinados = new ArrayList<>();
    }

    public void agregar(Empleado e) {
        subordinados.add(e);
    }

    @Override
    public void mostrar() {

        //Imprime el cargo principal
        System.out.println("+ " + cargo + ": " + nombre);

        // Listar cargos Directos
        for (Empleado e : subordinados) {
            if (e instanceof Cargo) {
                Cargo c = (Cargo) e;
                System.out.println("- " + c.cargo + ": " + c.nombre.replace(" a cargo de", ""));
            }
        }

        // Cada cargo imprime su propio bloque
        for (Empleado e : subordinados) {
            if (e instanceof Cargo) {
                ((Cargo) e).mostrarSubordinados();
            }
        }
    }

    // Metodo auxiliar solo para cargos
    public void mostrarSubordinados() {
        System.out.println("+ " + cargo + ": " + nombre);
        for (Empleado e : subordinados) {
            e.mostrar();
        }
    }
}