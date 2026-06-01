/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public abstract class Usuario {
    private int id,edad;
    private String cedula,nombres,direccionDomicilio;

    public Usuario() {
    }

    public Usuario(int id, int edad, String cedula, String nombres, String direccionDomicilio) {
        this.id = id;
        setEdad(edad);
        this.cedula = cedula;
        this.nombres = nombres;
        this.direccionDomicilio = direccionDomicilio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("Error: La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }
    
    public void mostrarDatos(){
        System.out.println("----DATOS PERSONALES----");
        System.out.println("Nombres: " +nombres);
        System.out.println("Edad: " +edad);
        System.out.println("Cedula: " +cedula);
        System.out.println("Id: " +id);
        System.out.println("Direccion: " +direccionDomicilio);
    }
    
    public void consultarMateriales(){ 
    }
   public void solicitarPrestamos(){   
    }
   public abstract String obtenerRol();
    }