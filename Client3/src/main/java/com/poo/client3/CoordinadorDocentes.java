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

public class CoordinadorDocentes extends Persona {

    private List<Persona> docentes = new ArrayList<>();

    public CoordinadorDocentes(String nombre, String codigo) {
        super(nombre, codigo);
    }

    public void agregar(Persona p) {
        docentes.add(p);
    }

    public void eliminar(Persona p) {
        docentes.remove(p);
    }

    @Override
    public void mostrar() {
        System.out.println("Coordinador de Docentes: " + nombre);
        for (Persona p : docentes) {
            p.mostrar();
        }
    }
}

