/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rep3parcial1;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class REP3PARCIAL1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Avion avioncito=null;
        Persona personita=null;
        int op;
        do{
            System.out.println("---MENU---");
            System.out.println("1.Registrar Avion");
            System.out.println("2.Registrar Persona");
            System.out.println("3.Asignar Aviones a persona");
            System.out.println("4.Mostrar Datos");
            System.out.println("5.Salir");
            System.out.println("Eliga una opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1:
                    avioncito = new Avion();
                    System.out.println("Ingrese el modelo del avion");
                    avioncito.setModelo(sc.nextLine());
                    System.out.println("Ingrese el color del avion");
                    avioncito.setColor(sc.nextLine());
                    System.out.println("Ingrese el numero del avion");
                    avioncito.setNumero(sc.nextInt());
                    sc.nextLine();break;
                case 2:
                    personita = new Persona();
                    System.out.println("Ingrese la cedula de la persona");
                    personita.setCedula(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese la edad de la persona");
                    personita.setEdad(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el nombre de la persona");
                    sc.nextLine();break;
                case 3:
                    try{
                        if (avioncito!=null && personita!=null) {
                            System.out.println("Aviones registrados con exito");
                            personita.setAvi(avioncito);
                            personita.agregarAvion();
                        }else{
                            System.out.println("Debe haber datos de avion o persona");
                        }
                        
                    }catch(Exception e){
                        System.out.println("ERROR "+e.getMessage());
                    }break;
                case 4:
                    if (personita!=null) {
                        personita.mostrarPersona();
                    }else{
                        System.out.println("Ingresar persona");
                    }break;
                    
                case 5:break;    
            } 
            
        }while(op!=5);
               
    }
    
}
