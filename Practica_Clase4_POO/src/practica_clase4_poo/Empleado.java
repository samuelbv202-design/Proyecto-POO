/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_clase4_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Empleado {
    //Atributos
     private String nombre;
     private int salarioBase=460,horasExtras,St;

    public Empleado() {
    }

    public Empleado(String nombre, int horasExtras, int St) {
        this.nombre = nombre;
        this.horasExtras = horasExtras;
        this.St = St;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(int salarioBase) {
        this.salarioBase = salarioBase;
    }

    public int getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(int horasExtras) {
        this.horasExtras = horasExtras;
    }

    public int getSt() {
        return St;
    }

    public void setSt(int St) {
        this.St = St;
    }
     
    
    //Metodos
     public void calcularSalarioTotal ( )throws Exception{
         if (horasExtras <0 ) {
             throw new Exception("Las horas extras no pueden ser negativas");
         }
         St = salarioBase+(horasExtras*10);
     }
     public void mostrarDatos( ){
      System.out.println("----INFORMACION DEL EMPLEADO----");
        System.out.println("El nombre del empleado es: "+ nombre );
        System.out.println("El Salario base del empleado es: " + salarioBase);
        System.out.println("Las horas extras del empleado son: "+ horasExtras );
        System.out.println("El salario total es de: "+ St );
    }
     
}
