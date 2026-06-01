/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relacionesclases;

/**
 *
 * @author PROFESIONAL
 */
public class Automovil {
    //Atributos
    private String placa,marca,modelo,color;

    public Automovil() {
    }

    public Automovil(String placa, String marca, String modelo, String color) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Automovil(Infraccion infraccion) {
        this.infraccion = infraccion;
    }
    
    
    Infraccion infraccion;
    public void mostrarDatosa(){
        System.out.println("---DATOS DEL VEHICULO---");
        System.out.println("Placa: "+placa);
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Color: "+color);
        if (infraccion!=null) {
             infraccion.mostrarInfraccion();
         }        
    }
    
}
