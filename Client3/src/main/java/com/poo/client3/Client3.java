/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.client3;

/**
 *
 * @author PROFESIONAL
 */
public class Client3 {

    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Ana", "E01");
        Estudiante e2 = new Estudiante("Luis", "E02");

        Docente d1 = new Docente("Carlos", "D01");
        Docente d2 = new Docente("Maria", "D02");

        DirectorCarrera directorCarrera =
                new DirectorCarrera("Juan", "DC01");
        directorCarrera.agregar(e1);
        directorCarrera.agregar(e2);

        CoordinadorDocentes coordinador =
                new CoordinadorDocentes("Pedro", "CD01");
        coordinador.agregar(d1);
        coordinador.agregar(d2);

        DirectorDepartamento directorDepto =
                new DirectorDepartamento("Laura", "DD01");
        directorDepto.agregar(directorCarrera);
        directorDepto.agregar(coordinador);

        directorDepto.mostrar();
    }
}