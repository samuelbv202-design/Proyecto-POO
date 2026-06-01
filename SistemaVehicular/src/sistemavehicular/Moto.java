/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemavehicular;

/**
 *
 * @author PROFESIONAL
 */
public class Moto extends Vehiculo{
    String paisfab;
    String ncilindros; 
    String refrigeracion;
    String kilometraje; 
    int nmultas; 

    public Moto() {
    }

    public Moto(String paisfab, String ncilindros, String refrigeracion, String kilometraje, int nmultas) {
        this.paisfab = paisfab;
        this.ncilindros = ncilindros;
        this.refrigeracion = refrigeracion;
        this.kilometraje = kilometraje;
        this.nmultas = nmultas;
    }

    public Moto(String paisfab, String ncilindros, String refrigeracion, String kilometraje, int nmultas, String marca, String modelo, String color, String placa, int anio) {
        super(marca, modelo, color, placa, anio);
        this.paisfab = paisfab;
        this.ncilindros = ncilindros;
        this.refrigeracion = refrigeracion;
        this.kilometraje = kilometraje;
        this.nmultas = nmultas;
    }

    public String getPaisfab() {
        return paisfab;
    }

    public void setPaisfab(String paisfab) {
        this.paisfab = paisfab;
    }

    public String getNcilindros() {
        return ncilindros;
    }

    public void setNcilindros(String ncilindros) {
        this.ncilindros = ncilindros;
    }

    public String getRefrigeracion() {
        return refrigeracion;
    }

    public void setRefrigeracion(String refrigeracion) {
        this.refrigeracion = refrigeracion;
    }

    public String getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(String kilometraje) {
        this.kilometraje = kilometraje;
    }

    public int getNmultas() {
        return nmultas;
    }

    public void setNmultas(int nmultas) {
        this.nmultas = nmultas;
    }
    
    @Override
    public void mostrarVehiculo(){
        super.mostrarVehiculo();
        System.out.println("----DATOS MOTO----");
        System.out.println("Pais Fabricacion: " + paisfab);
        System.out.println("Cilindros: " + ncilindros);
        System.out.println("Refrigeracion: " + refrigeracion);
        System.out.println("Kilometraje: " + kilometraje);
        System.out.println("Numero multas: " + nmultas);
    }
    
}