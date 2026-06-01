/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_clase2_poo;

/**
 *
 * @author PROFESIONAL
 */
public class Vehiculo {
    //Atributos
    private String marca, modelo, estado;
    private int anio_fab;
    private boolean matriculado;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, String estado, int anio_fab) {
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.anio_fab = anio_fab;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getAnio_fab() {
        return anio_fab;
    }

    public void setAnio_fab(int anio_fab) {
        this.anio_fab = anio_fab;
    }

    public boolean isMatriculado() {
        return matriculado;
    }

    public void setMatriculado(boolean matriculado) {
        this.matriculado = matriculado;
    }
    
    
    
    //Metodos
    public void revisionVehicular() throws Exception {
    if (anio_fab < 1996) { // Más de 30 años
        this.estado = "usado malo";
        throw new Exception("El vehiculo tiene mas de 30 anios y su estado es critico.");
    } else if (anio_fab < 2015) {
        this.estado = "usado bueno";
    } else if (anio_fab < 2024) {
        this.estado = "seminuevo";
    } else {
        this.estado = "nuevo";
    }
}
    public void matricular( ){
        if (!estado.equalsIgnoreCase("usado malo")) {
           matriculado= true;
           System.out.println("Vehiculo matriculado");
        }else{
            System.out.println("No se puede matricular el vehiculo");
        }
    
}
    public void mostrarDatos( ){
        System.out.println("----INFORMACION DEL VEHICULO----");
        System.out.println("El vehiculo es de marca: "+ marca );
        System.out.println("El vehiculo es de modelo: " + modelo);
        System.out.println("El estado del vehiculo es de: "+ estado );
        System.out.println("El anio del vehiculo es de: "+ anio_fab );
        System.out.println("Vehiculo matriculado: "+ (matriculado ? "Si":"No") );
}
}
