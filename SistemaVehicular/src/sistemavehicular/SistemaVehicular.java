/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemavehicular;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class SistemaVehiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Auto autito = new Auto();
        Moto motito = new Moto();
        Scanner sc = new Scanner(System.in);
        
        int op=0;
        do{
            System.out.println("------MENU------");
            System.out.println("1. Ingresar Datos Paciente");
            System.out.println("2. Ingresar Datos Doctor");
            System.out.println("3. Mostrar Datos");
            System.out.println("4. Salir");
            System.out.println("Ingrese una opcion: ");
            op=sc.nextInt();
            sc.nextLine();
            
            switch(op){
                
                case 1:
                    System.out.println("Ingrese la marca del auto: ");
                    autito.setMarca(sc.nextLine());
                    System.out.println("Ingrese el modelo del auto: ");
                    autito.setModelo(sc.nextLine());
                    System.out.println("Ingrese el color del auto: ");
                    autito.setColor(sc.nextLine());
                    System.out.println("Ingrese la placa del auto: ");
                    autito.setPlaca(sc.nextLine());
                    System.out.println("Ingrese el anio de fabricacion del auto: ");
                    autito.setAnio(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("Ingrese el pais de fabricacion del auto: ");
                    autito.setFabricacion(sc.nextLine());
                    System.out.println("Ingrese el tipo de combustible del auto: ");
                    autito.setCombustible(sc.nextLine());
                    System.out.println("Ingrese el kilometraje del auto: ");
                    autito.setKilometraje(sc.nextLine());
                    System.out.println("Ingrese el numero del motor del auto: ");
                    autito.setMotor(sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Ingrese el numero de duenios: ");
                    autito.setNduenios(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("Auto Ingresado con exito!!");
                    break;
                    
                case 2:
                    System.out.println("Ingrese la marca del auto: ");
                    motito.setMarca(sc.nextLine());
                    System.out.println("Ingrese el modelo del auto: ");
                    motito.setModelo(sc.nextLine());
                    System.out.println("Ingrese el color del auto: ");
                    motito.setColor(sc.nextLine());
                    System.out.println("Ingrese la placa del auto: ");
                    motito.setPlaca(sc.nextLine());
                    System.out.println("Ingrese el anio de fabricacion del auto: ");
                    motito.setAnio(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("Ingrese el pais de fabricacion de la moto: ");
                    motito.setPaisfab(sc.nextLine());
                    System.out.println("Ingrese el numero de cilindros de la moto: ");
                    motito.setNcilindros(sc.nextLine());
                    System.out.println("Ingrese el tipo de refrigeracion de la moto: ");
                    motito.setRefrigeracion(sc.nextLine());
                    System.out.println("Ingrese kilometraje de la moto: ");
                    motito.setKilometraje(sc.nextLine());
                    System.out.println("Ingrese el numero de multos: ");
                    motito.setNmultas(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("Moto Ingresada con exito!!");
                    
                    break;
                    
                case 3: 
                    autito.mostrarVehiculo();
                    motito.mostrarVehiculo();
                    break;
                    
                case 4: 
                    System.out.println("Cerrando sistema vehicular........");
                    break; 
                    
                default: 
                     System.out.println("Opcion no valida!!!! ");
            }
        }while(op!=4);
    }
}