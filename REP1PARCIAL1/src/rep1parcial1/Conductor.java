/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep1parcial1;

/**
 *
 * @author PROFESIONAL
 */
public class Conductor {
    private int idConductor;
    private String nombre,licencia;
    private Vehiculo vehiculoAsignado;    

    public Conductor() {
    }

    public Conductor(int idConductor, String nombre, String licencia, Vehiculo vehiculoAsignado) {
        this.idConductor = idConductor;
        this.nombre = nombre;
        this.licencia = licencia;
        this.vehiculoAsignado = vehiculoAsignado;
    }

    
    
    public int getIdConductor() {
        return idConductor;
    }

    public void setIdConductor(int idConductor) {
        this.idConductor = idConductor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    public void setVehiculoAsignado(Vehiculo vehiculoAsignado) {
        this.vehiculoAsignado = vehiculoAsignado;
    }
    
    
    
    
    
    public void mostrarConductor(){
        System.out.println("DATOS DEL CONDUCTOR");
        System.out.println("ID Conductor: "+idConductor);
        System.out.println("Nombre: "+nombre);
        System.out.println("Licencia: "+licencia);
        if (vehiculoAsignado!=null) {
            System.out.println("Vehiculo asignado");
            vehiculoAsignado.mostrarVehiculo();
        }else{
            System.out.println("El conductor no tiene vehiculo asignado");
        }
       
    }
}
