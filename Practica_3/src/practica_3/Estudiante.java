/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_3;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante {
           
        String nombre, apellido;
        int edad, promedio;

    public Estudiante(String nombre, String apellido, int edad, int promedio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.promedio = promedio;
    }

    Estudiante() {
    }
        
        
        public void mostrarDatos(){
            System.out.println("----Datos Estudiante----"+ "\nNombre" + nombre + "\nApellido: "+ apellido +"\nEdad: "+ edad +"\npromedio: "+ promedio );   
        }
    }


