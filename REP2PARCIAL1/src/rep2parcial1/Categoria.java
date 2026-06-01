/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rep2parcial1;

import java.util.ArrayList;

/**
 *
 * @author PROFESIONAL
 */
public class Categoria {
    private String nombreCategoria,descripcion;
    private Producto product;
    private ArrayList<Producto> productos = new ArrayList<>();
    
    //private ArrayList<nombreClase> objeto = new ArrayList<>();
    
    public Categoria() {
    }

    public Categoria(String nombreCategoria, String descripcion) {
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
    }

    
    

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Producto getProduct() {
        return product;
    }

    public void setProduct(Producto product) {
        this.product = product;
    }

  
   
    
    
    public void mostrarInventario(){
        System.out.println("---DATOS DEL INVENTARIO---");
        System.out.println("NombreCategoria:"+nombreCategoria);
        System.out.println("Descripcion: "+descripcion);
     
        if(product!=null){
            System.out.println("Productos asignados con exito");
            for (Producto a: productos) {
                a.mostrarProducto();
            }
        }else{
            System.out.println("No existen productos en Categoria");
        } 
}
    public void agregarProducto() throws Exception{
        if (product.getCantidad() <0) {
            throw new Exception("Tiene que ingresar productos");
        }else{
            productos.add(product);
        }
    }

}