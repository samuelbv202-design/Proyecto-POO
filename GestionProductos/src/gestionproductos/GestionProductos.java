/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionproductos;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class GestionProductos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombreProducto;
        int n,stock;
        double precio;
        
      
        System.out.println("Cuantos productos desea ingresar");
        n = sc.nextInt();
        sc.nextLine();
        
        Productos[] product = new Productos[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese el nombre del producto");
            nombreProducto = sc.nextLine();
            System.out.println("Ingrese el precio del producto");
            precio= sc.nextDouble();
            System.out.println("Stock inicial");
            stock = sc.nextInt();
            sc.nextLine();
            
            product[i] = new Productos(nombreProducto,precio,stock);
            System.out.println("¿Cuánto desea vender?");
            int cant = sc.nextInt();
            sc.nextLine();
            product[i].vender(cant);
            System.out.println("¿Cuánto desea reabasteser?");
            cant = sc.nextInt();
            sc.nextLine();
            product[i].reabastecer(cant);
           
            product[i].mostrarProducto();
        }
    }
    
}
