/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionproductos;

/**
 *
 * @author PROFESIONAL
 */
public class Productos {
    //Atributos
    private String nombreProducto,estado;
    private int stock;
    private double precio;

    public Productos(String nombreProducto, double precio, int stock) {
        this.nombreProducto = nombreProducto;
        this.estado = "Disponible";
        this.precio = precio;
        this.stock = stock;
    }

    public Productos() {
        
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
    //Metodos
    public void  vender(int cantidad){
        if (cantidad <= stock) {
            stock = stock-cantidad;
            System.out.println("Venta realizada con exito");
        }else{
            System.out.println("No hay stock suficiente para realizar la venta");
        }
        verificarEstado();
    }
    public void  reabastecer(int cantidad){
        if (cantidad >0) {
            stock = stock + cantidad;
            System.out.println("Stock restablecido");
        }else{
            System.out.println("No se pueden ingresar cantidades negativas");
        }
        verificarEstado();
    }
    public void  verificarEstado(){
        if (stock == 0) {
            System.out.println("El producto esta Agotado");
            estado = "Agotado";
        }else{
            System.out.println("El producto esta Disponible");
            estado= "Disponible";
        }
        
    }
    public void  mostrarProducto(){
        System.out.println("Informacion Del Producto");
        System.out.println("Nombre: "+nombreProducto);
        System.out.println("Estado: "+estado);
        System.out.println("Precio $"+precio);
        System.out.println("stock: "+stock);
    }
            
}
