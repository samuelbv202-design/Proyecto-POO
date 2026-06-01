/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemavehicular;

/**
 *
 * @author PROFESIONAL
 */
public class Auto extends Vehiculo{
    String fabricacion;
    String kilometraje;
    String combustible;
    double motor; 
    int nduenios;

    public Auto() {
    }

    public Auto(String fabricacion, String kilometraje, String combustible, double motor, int nduenios) {
        this.fabricacion = fabricacion;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.motor = motor;
        this.nduenios = nduenios;
    }

    public Auto(String fabricacion, String kilometraje, String combustible, double motor, int nduenios, String marca, String modelo, String color, String placa, int anio) {
        super(marca, modelo, color, placa, anio);
        this.fabricacion = fabricacion;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.motor = motor;
        this.nduenios = nduenios;
    }

    public String getFabricacion() {
        return fabricacion;
    }

    public void setFabricacion(String fabricacion) {
        this.fabricacion = fabricacion;
    }

    public String getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(String kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    public double getMotor() {
        return motor;
    }

    public void setMotor(double motor) {
        this.motor = motor;
    }

    public int getNduenios() {
        return nduenios;
    }

    public void setNduenios(int nduenios) {
        this.nduenios = nduenios;
    }
    
    
    @Override
    public void mostrarVehiculo(){
        super.mostrarVehiculo();
        System.out.println("----DATOS AUTO----");
        System.out.println("Fabricacion: " + fabricacion);
        System.out.println("Combustible: " + combustible);
        System.out.println("Motor: " + motor);
        System.out.println("Dueños: " + nduenios);
    
    }
    
    
}