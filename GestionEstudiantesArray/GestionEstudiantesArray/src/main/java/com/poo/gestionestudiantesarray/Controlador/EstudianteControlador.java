/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.gestionestudiantesarray.Controlador;

import com.poo.gestionestudiantesarray.Modelo.Estudiante;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author matiy
 */


public class EstudianteControlador {


    private static List<Estudiante> listaEstudiantes = new ArrayList<>();


    public List<Estudiante> Listar() {
        return listaEstudiantes;
    }

    public void Crear(Estudiante estudiante) {
        listaEstudiantes.add(estudiante);
        System.out.println("Estudiante agregado a la lista: " + estudiante.getNombre());
    }


    public void Eliminar(int id) {

        listaEstudiantes.removeIf(e -> e.getId() == id);
        System.out.println("Estudiante con ID " + id + " eliminado.");
    }


    public void Actualizar(Estudiante estudianteNuevo) {
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            Estudiante estudianteGuardado = listaEstudiantes.get(i);


            if (estudianteGuardado.getId() == estudianteNuevo.getId()) {


                listaEstudiantes.set(i, estudianteNuevo);
                System.out.println("Estudiante actualizado correctamente.");
                return; 
            }
        }
    }
}
