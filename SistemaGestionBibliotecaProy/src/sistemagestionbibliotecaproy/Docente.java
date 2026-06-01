/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public class Docente extends Usuario{
    private String departamento,especialidad;

    public Docente() {
    }

    public Docente(String departamento, String especialidad) {
        this.departamento = departamento;
        this.especialidad = especialidad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos(); 
        System.out.println("----DATOS DOCENTE----");
        System.out.println("Departamento: " +departamento);
        System.out.println("Especialidad: " +especialidad);
    }
    
    @Override
    public String obtenerRol() {
       return "Docente del departamento de " + departamento;
    }
    
    
}