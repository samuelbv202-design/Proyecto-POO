/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;
import java.time.LocalDate;
/**
 *
 * @author admin
 */
public abstract class MaterialBiblioteca {
    private String codigo,titulo,autor;
    private int anioPublicacion;
    private boolean disponible;

    public MaterialBiblioteca() {
        this.disponible = true;
    }

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion);
        this.disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    
    
    public void mostrarLibro(){
        System.out.println("----DATOS LIBRO----");
        System.out.println("Titulo: " +titulo);
        System.out.println("Autor: " +autor);
        System.out.println("Anio Publicacion: " +anioPublicacion);
        System.out.println("Codigo: " +codigo);
    }

    public void setAnioPublicacion(int anioPublicacion) {
        int anioActual = LocalDate.now().getYear();
        if (anioPublicacion > anioActual) {
            throw new IllegalArgumentException("Error: El año de publicación no puede ser en el futuro.");
        }
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public abstract double calcularMulta(int diasRetraso);
    public abstract void mostrarInformacion();
}