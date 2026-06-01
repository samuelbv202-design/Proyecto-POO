/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.principal;

/**
 *
 * @author PROFESIONAL
 */
public class Principal {

    public static void main(String[] args) {

        Cargo directorDepartamento = new Cargo("Director Departamento", "Ing. Juan a cargo de ");

        Cargo directorCarrera = new Cargo("Director Carrera", "Ing. Luis a cargo de");
        directorCarrera.agregar(new Persona("Estudiante", "Ana"));
        directorCarrera.agregar(new Persona("Estudiante", "Pedro"));
        directorCarrera.agregar(new Persona("Estudiante", "MarIa"));

        Cargo coordinadorDocentes = new Cargo("Coordinador Docentes", "Dr. Carlos a cargo de");
        coordinadorDocentes.agregar(new Persona("Docente", "Ing. Jose"));
        coordinadorDocentes.agregar(new Persona("Docente", "Ing. Lucia"));
        coordinadorDocentes.agregar(new Persona("Docente", "Ing. Miguel"));

        directorDepartamento.agregar(directorCarrera);
        directorDepartamento.agregar(coordinadorDocentes);

        directorDepartamento.mostrar();
    }
}