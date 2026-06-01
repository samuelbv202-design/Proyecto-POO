/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

import java.time.LocalDate;

/**
 *
 * @author PROFESIONAL
 */
public class Prestamo {
    private Usuario usuario;
    private MaterialBiblioteca material;
    private LocalDate fechaPrestamo,fechaDevolucion;
    private double multa;

    public Prestamo() {
    }

    public Prestamo(Usuario usuario, MaterialBiblioteca material, LocalDate fechaPrestamo, LocalDate fechaDevolucion, double multa) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = fechaDevolucion;
        this.multa = 0.0;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public MaterialBiblioteca getMaterial() {
        return material;
    }

    public void setMaterial(MaterialBiblioteca material) {
        this.material = material;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }
    
    
    
    
    public void registrarPrestamo(){
         
    }
    public void registrarDevolucion(){
    
    }
    
}
