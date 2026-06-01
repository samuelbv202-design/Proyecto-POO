/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relacionesclases;

import java.util.Date;

/**
 *
 * @author PROFESIONAL
 */
public class Infraccion {
    private int numero;
    private Date fecha;
    String nombrePersona,lugar,tipoInfraccion,estado;
    private double costo;

    public Infraccion() {
    }
    

    public Infraccion(int numero, Date fecha, String nombrePersona, String lugar, String tipoInfraccion, String estado, double costo) {
        this.numero = numero;
        this.fecha = fecha;
        this.nombrePersona = nombrePersona;
        this.lugar = lugar;
        this.tipoInfraccion = tipoInfraccion;
        this.estado = estado;
        this.costo = costo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getTipoInfraccion() {
        return tipoInfraccion;
    }

    public void setTipoInfraccion(String tipoInfraccion) {
        this.tipoInfraccion = tipoInfraccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
    
    
   
     public void mostrarInfraccion(){
            System.out.println("---DATOS DE LA INFRACCION--");
            System.out.println("Numero de la Infraccion: "+numero);
            System.out.println("Nombre de la persona: "+nombrePersona);
            System.out.println("Fecha: "+fecha);
            System.out.println("Lugar de infraccion: "+lugar);
            System.out.println("Tipo: "+tipoInfraccion);
            System.out.println("Costo: "+costo);
            System.out.println("Estado: "+estado);
            
        }
}
