/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.gestionestudiantes.Modelo;

/**
 *
 * @author HP-i7
 */
public class Estudiante {
    private int ID;
    private String Nombre;
    private String Apellido;
    private String Email;
    private int Edad;
    private String Carrera;

    public Estudiante(int ID, String Nombre, String Apellido, String Email, int Edad, String Carrera) {
        this.ID = ID;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Email = Email;
        this.Edad = Edad;
        this.Carrera = Carrera;
    }

    public int getID() {
        return ID;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    public String getCarrera() {
        return Carrera;
    }

    public void setCarrera(String Carrera) {
        this.Carrera = Carrera;
    }

    
    
}
