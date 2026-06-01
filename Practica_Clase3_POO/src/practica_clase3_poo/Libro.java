/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_clase3_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Libro {
    //Atributos
    String titulo, autor,estado;
    int paginas;

    public Libro() {
    }

    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.estado = "Disponible";
        this.paginas = paginas;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }
    
    
       //Metodos
    public void prestar() throws Exception {
    if (estado.equalsIgnoreCase("Prestado")) {
        throw new Exception("El libro '" + titulo + "' ya se encuentra prestado.");
    }
    
    if (estado.equalsIgnoreCase("Disponible")) {
        estado = "Prestado";
        System.out.println("Exito: El libro ha sido prestado.");
    } else {
        System.out.println("No se puede prestar el libro en su estado actual.");
    }
}

public void devolver() {
    if (estado.equalsIgnoreCase("Prestado")) {
        estado = "Disponible";
        System.out.println("Exito: El libro se ha devuelto con exito.");
    } else {
        System.out.println("Error: El libro no puede devolverse porque no estaba prestado.");
    }
}
    public void mostrarInfo(){
        System.out.println("----INFORMACION DEL LIBRO----");
        System.out.println("El titulo del libro es: "+ titulo );
        System.out.println("El autor del libro es: " + autor);
        System.out.println("El estado del libro es de: "+ estado );
        System.out.println("Las paginas del libro es de: "+ paginas );
      
    }  
}
