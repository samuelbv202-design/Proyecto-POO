/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public class Revista extends MaterialBiblioteca implements IPrestamo {
    private int numeroEdicion;
    private String categoria;

    public Revista() {
    }

    public Revista(int numeroEdicion, String categoria) {
        this.numeroEdicion = numeroEdicion;
        this.categoria = categoria;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    
    
     @Override
    public void mostrarLibro() {
        super.mostrarLibro(); 
        System.out.println("----DATOS REVISTA----");
        System.out.println("Numero Edicion: " +numeroEdicion);
        System.out.println("Categoria: " + categoria);
    }
    
    @Override
    public double calcularMulta(int diasRetraso) {
       return diasRetraso * 1.0;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("REVISTA [" + getCodigo() + "] " + getTitulo() + " | Edicion: " + numeroEdicion + " | Categoria: " + categoria);
    }

    @Override
    public void prestar() throws Exception {
       if (!isDisponible()) {
            throw new Exception("La revista ya se encuentra prestada.");
        }
        setDisponible(false);
    }

    @Override
    public void devolver() {
       setDisponible(true);
    }
    
}