/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep2parcial1;

/**
 *
 * @author PROFESIONAL
 */
public class Producto {
    private String nombre,codigo;
    private int cantidad;
    private double precio;

    public Producto() {
    }
    

    public Producto(String nombre, String codigo, int cantidad, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public void mostrarProducto(){
        System.out.println("---DATOS DEL PRODUCTO---");
        System.out.println("Nombre: "+nombre );
        System.out.println("Codigo: "+codigo);
        System.out.println("Cantidad: "+cantidad);
        System.out.println("Precio: "+precio);
    }
    
}
