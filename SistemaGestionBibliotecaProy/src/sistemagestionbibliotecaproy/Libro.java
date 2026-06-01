/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public class Libro extends MaterialBiblioteca implements IPrestamo{
    private String genero;
    private int numeroPaginas;

    public Libro() {
    }

    public Libro(String genero, int numeroPaginas) {
        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void mostrarLibro() {
        super.mostrarLibro(); 
        System.out.println("----DATOS REVISTA----");
        System.out.println("Genero: " +genero);
        System.out.println("Numero paginas: " + numeroPaginas);
    }
    
    
    @Override
    public double calcularMulta(int diasRetraso) {
      return diasRetraso * 0.50;
    }

    @Override
    public void mostrarInformacion() {
       System.out.println("LIBRO [" + getCodigo() + "] " + getTitulo() + " | Autor: " + getAutor() + " | Genero: " + genero);
    }

    @Override
    public void prestar() throws Exception {
   if (!isDisponible()) {
            throw new Exception("El libro ya se encuentra prestado.");
        }
        setDisponible(false);
    }

    @Override
    public void devolver() {
       setDisponible(true);
    }
    
}
