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

public class DirectorCarrera extends Persona {

    private List<Persona> estudiantes = new ArrayList<>();

    public DirectorCarrera(String nombre, String codigo) {
        super(nombre, codigo);
    }

    public void agregar(Persona p) {
        estudiantes.add(p);
    }

    public void eliminar(Persona p) {
        estudiantes.remove(p);
    }

    @Override
    public void mostrar() {
        System.out.println("Director de Carrera: " + nombre);
        for (Persona p : estudiantes) {
            p.mostrar();
        }
    }
}
