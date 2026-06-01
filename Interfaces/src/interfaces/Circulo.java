/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaces;

/**
 *
 * @author PROFESIONAL
 */
public class Circulo implements IRotable, IFigura, IDibujable{
    private double radio;
    private double pi=3.141516;

    public Circulo() {
    }

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getPi() {
        return pi;
    }

    public void setPi(double pi) {
        this.pi = pi;
    }
    
    @Override
    public void rotar() {
        System.out.println("Se ha rotado el circulo");
    }

    @Override
    public double calcularArea() {
        return pi * Math.pow(radio,2); 
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando un circulo");
    }
    
}