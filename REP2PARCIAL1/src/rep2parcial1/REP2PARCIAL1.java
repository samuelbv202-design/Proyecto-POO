/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rep2parcial1;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class REP2PARCIAL1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Producto productito = null;
        Categoria categorita=null;
        int op;
        do{
            System.out.println("----MENU----");
            System.out.println("1.Agregar Productos");
            System.out.println("2.Agregar Categoria");
            System.out.println("3.Asignar productos a la categoria");
            System.out.println("4.Mostrar Datos");
            System.out.println("5.Salir");
            System.out.println("Seleccione una opcion");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    productito = new Producto();
                    System.out.println("Ingrese el nombre del producto");
                    productito.setNombre(sc.nextLine());
                    System.out.println("Ingrese el codigo del producto");
                    productito.setCodigo(sc.nextLine());
                    System.out.println("Ingrese la cantidad del producto");
                    productito.setCantidad(sc.nextInt());
                    System.out.println("Ingrese el precio del producto");
                    productito.setPrecio(sc.nextDouble());
                    sc.nextLine();break;
                case 2:
                    categorita = new Categoria();
                    System.out.println("Ingrese el nombre de la categoria");
                    categorita.setNombreCategoria(sc.nextLine());
                    System.out.println("Ingrese la descripcion de la categoria");
                    categorita.setDescripcion(sc.nextLine());break;
                case 3:
                    try{
                        if(productito!=null && categorita!=null){
                            categorita.setProduct(productito);
                            categorita.agregarProducto();
                            System.out.println("El producto se ha asignado con exito");
                        }else{
                            System.out.println("Tiene que ingresar un producto o una categoria");
                        }
                    }catch(Exception e){
                        System.out.println("Error"+e.getMessage());
                    }break;
                case 4:
                    if (categorita!=null) {
                        categorita.mostrarInventario();
                    }else{
                        System.out.println("Ingrese una categoria");
                    }
                case 5:break;
                    
            }
                    
            
        }while(op!=5);
    }
    
}
