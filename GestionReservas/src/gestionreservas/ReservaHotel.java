/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionreservas;

/**
 *
 * @author PROFESIONAL
 */
public class ReservaHotel {
    //Atributos
    String nombreCliente,tipoHabitacion,estado;
    int numeroNoches;
    double precioPorNoche;

    public ReservaHotel(String nombreCliente, String tipoHabitacion, int numeroNoches, double precioPorNoche) {
        this.nombreCliente = nombreCliente;
        this.tipoHabitacion = tipoHabitacion;
        this.estado = "Reservado";
        this.numeroNoches = numeroNoches;
        this.precioPorNoche = precioPorNoche;
    }

    public ReservaHotel() {
        this.estado = "Reservado";
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }

    public void setNumeroNoches(int numeroNoches) {
        this.numeroNoches = numeroNoches;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

   
    
    
    
    
    //Metodos
    public double calcularTotal(){
        return numeroNoches * precioPorNoche; 
    }
    public void confirmarReserva(){
        if (estado.equalsIgnoreCase("Reservado")) {
            estado= "Ocupado";    
            System.out.println("Esta reservado");
        }else{
            System.out.println("No se pudo reservar");
        }
    }
    public void finalizarReserva(){
        if (estado.equalsIgnoreCase("Ocupado")) {
            estado= "Finalizado";    
            System.out.println("La reserva esta finalizada");
        }else{
            System.out.println("No se pudo finalizar la reserva");
        }
    }
    public void mostrarReserva(){
        System.out.println("---Datos de la reserva---");
        System.out.println("Nombre: "+nombreCliente);
        System.out.println("Habitacion: "+tipoHabitacion);
        System.out.println("Noches: "+numeroNoches);
        System.out.println("Precio por noche: "+precioPorNoche);
        System.out.println("Estado: "+estado);
        System.out.println("Total a pagar: "+calcularTotal());
    }
    
      
    
}
