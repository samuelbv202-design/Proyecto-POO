/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package relacionesclases;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class RelacionesClases {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Persona man=null;
        Automovil autito=null;
        Infraccion infraccion = null;
        int op;
        do{
            System.out.println("---Menu----");
            System.out.println("1.Registrar persona");
            System.out.println("2.Ingresar Automovil");
            System.out.println("3.Asignar el vehiculo a la persona");
            System.out.println("4.Registrar Infraccion");
             System.out.println("5.Motrar Datos");
             System.out.println("6.Salir");
            System.out.println("Ingrese una opcion");
            op = sc.nextInt();
              sc.nextLine();
            
            switch(op){
                case 1:
                    man = new Persona();
                    System.out.println("Ingrese sus nombres");
                     man.setNombres(sc.nextLine());
                     System.out.println("Ingrese la cedula");
                     man.setCedula(sc.nextInt());
                     System.out.println("Ingrese la edad");
                     man.setEdad(sc.nextInt());
                     sc.nextLine();
                     System.out.println("Ingrese la expedicion");
                     man.setExpedido(sc.nextLine());
                     System.out.println("Persona registrada con exito");break;
                case 2:
                    autito = new Automovil();
                    System.out.println("Ingrese la placa del Automovil");
                    autito.setPlaca(sc.nextLine());
                    System.out.println("Ingrese la marca del Automovil");
                    autito.setMarca(sc.nextLine());
                    System.out.println("Ingrese el modelo del Automovil");
                    autito.setModelo(sc.nextLine());
                    System.out.println("Ingrese el color del Automovil");
                    autito.setColor(sc.nextLine());
                    System.out.println("Vehiculos registrada con exito");break;
                case 3:
                    if (man!=null && autito != null) {
                    man.setAutomovil(autito);
                    //lol
                    man.agregarAutomovil();
                    System.out.println("Automovil asignado");
                    }else{
                        System.out.println("No existen datos de persona y automovil");
                    }break;
                case 4:
                    if (autito!=null) {
                        infraccion = new Infraccion();
                        System.out.println("Ingrese numero de infraccion");
                        infraccion.setNumero(sc.nextInt());
                        sc.nextLine();
                        System.out.println("Ingrese el nombre de la persona");
                        infraccion.setNombrePersona(sc.nextLine());
                        System.out.println("Ingrese el lugar de la infraccion");
                        infraccion.setLugar(sc.nextLine());
                        System.out.println("Ingrese el tipo de infraccion");
                        infraccion.setTipoInfraccion(sc.nextLine());
                        System.out.println("Ingrese el estado de la infraccion");
                        infraccion.setEstado(sc.nextLine());
                        System.out.println("Ingrese el costo ");
                        infraccion.setCosto(sc.nextDouble());
                        System.out.println("Infraccion registrada con exito");
                    }else{
                        System.out.println("Debe crear un automovil");
                    }break;
                case 5:
                    if (man!=null) {
                        man.mostrarDatos();
                    }else{
                        System.out.println("Ingresar una persona");
                    }break;
                case 6:break;
                    default:
                      System.out.println("Opcion no valida!!");
            }
    
        }while(op!=6);
        sc.close();
    }
    
    
}
