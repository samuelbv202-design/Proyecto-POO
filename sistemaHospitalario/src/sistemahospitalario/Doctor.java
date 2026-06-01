/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemahospitalario;

/**
 *
 * @author PROFESIONAL
 */
public class Doctor extends Persona{
    String nombredoc;
    String especialidad;
    String contacto;

    public Doctor() {
    }

    public Doctor(String nombredoc, String especialidad, String contacto) {
        this.nombredoc = nombredoc;
        this.especialidad = especialidad;
        this.contacto = contacto;
    }

    public Doctor(String nombredoc, String especialidad, String contacto, String nombre, String apellido, String cedula, String direccion, int edad) {
        super(nombre, apellido, cedula, direccion, edad);
        this.nombredoc = nombredoc;
        this.especialidad = especialidad;
        this.contacto = contacto;
    }

    public String getNombredoc() {
        return nombredoc;
    }

    public void setNombredoc(String nombredoc) {
        this.nombredoc = nombredoc;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }
    
    
    @Override
    public void mostrarPersona(){
        super.mostrarPersona();
    System.out.println("-------DATOS DOCTOR-------");
        System.out.println("Cogigo: " + nombredoc);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Contacto: " + contacto);
    }
}