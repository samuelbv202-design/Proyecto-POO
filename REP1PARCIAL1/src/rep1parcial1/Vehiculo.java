/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep1parcial1;

/**
 *
 * @author PROFESIONAL
 */
public class Vehiculo {
    private String placa,modelo;
    private int anio;

    public Vehiculo() {
    }
    

    public Vehiculo(String placa, String modelo, int anio) {
        this.placa = placa;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    
    
    
    public void mostrarVehiculo(){
        System.out.println("DATOS DEL VEHICULO");
        System.out.println("Placa: "+placa);
        System.out.println("Modelo: "+modelo);
        System.out.println("Anio: "+anio);
    }
}
