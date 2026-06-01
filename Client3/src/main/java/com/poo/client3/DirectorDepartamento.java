/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.client3;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PROFESIONAL
 */


public class DirectorDepartamento extends Persona {

    private List<Persona> cargos = new ArrayList<>();

    public DirectorDepartamento(String nombre, String codigo) {
        super(nombre, codigo);
    }

    public void agregar(Persona p) {
        cargos.add(p);
    }

    public void eliminar(Persona p) {
        cargos.remove(p);
    }

    @Override
    public void mostrar() {
        System.out.println("Director de Departamento: " + nombre);
        for (Persona p : cargos) {
            p.mostrar();
        }
    }
}