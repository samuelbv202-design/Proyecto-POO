/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlestudiantes;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class Estudiante {
    //atributos
    String nombre, carrera,estado;
    double promedio;

    public Estudiante(String nombre, String carrera, String estado, double promedio) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.estado = estado;
        this.promedio = promedio;
    }

    public Estudiante() {
    }
    
    
    //Metodos
    public void evaluarEstado(){
        if (promedio < 0 || promedio > 20) {
            System.out.println("Error: El promedio debe estar entre 0 y 20.");
            this.estado = "Invalido";
        } else {
            if (promedio >= 14) {
                this.estado = "Aprobado";
            } else {
                this.estado = "Reprobado";
            }
            System.out.println("Estado evaluado: " + this.estado);
        }
    }
    public void actualizarPromedio( ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nuevo promedio (0-20):");
        double nuevoPromedio = sc.nextDouble();

        // Aplicamos el control de entrada
        if (nuevoPromedio >= 0 && nuevoPromedio <= 20) {
            this.promedio = nuevoPromedio;
            System.out.println("Promedio actualizado correctamente.");
            // Opcional: Re-evaluar el estado automáticamente al cambiar nota
            evaluarEstado();
        } else {
            System.out.println("Error: No se puede ingresar números negativos o mayores a 20.");
        }
    }
    public void mostrarInformacion( ){
        System.out.println("Los datos del estudiante son:");
        System.out.println("Nombre: "+ nombre);
        System.out.println("Carrera: "+carrera);
        System.out.println("Estado: "+estado);
        System.out.println("Promedio: "+promedio);
        
    }
    
}
