/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemahospitalario;

import java.util.Scanner;

/**
 *
 * @author PROFESIONAL
 */
public class SistemaHospitalario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Paciente pa1 = new Paciente();
        Doctor doc1 = new Doctor();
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
                    System.out.println("Ingrese el nombre del paciente: ");
                    pa1.setNombre(sc.nextLine());
                    System.out.println("Ingrese el apellido del paciente: ");
                    pa1.setApellido(sc.nextLine());
                    System.out.println("Ingrese la edad del paciente: ");
                    pa1.setEdad(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese la cedula del paciente: ");
                    pa1.setCedula(sc.nextLine());
                    System.out.println("Ingrese la direccion del paciente: ");
                    pa1.setDireccion(sc.nextLine());
                    
                    
                    System.out.println("Ingrese los sintomas del paciente: ");
                    pa1.setSintomas(sc.nextLine());
                    System.out.println("Ingrese el sintoma la enfermedad del paciente: ");
                    pa1.setEnfermedad(sc.nextLine());
                    System.out.println("Ingrese la medicacion del paciente: ");
                    pa1.setMedicacion(sc.nextLine());
                    System.out.println("Ingrese el numero del tutor: ");
                    pa1.setNtutor(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("Paciente Ingresado con exito!!");
                    break;
                    
                case 2:
                    System.out.println("Ingrese el nombre del doctor: ");
                    doc1.setNombre(sc.nextLine());
                    System.out.println("Ingrese el apellido del doctor: ");
                    doc1.setApellido(sc.nextLine());
                    System.out.println("Ingrese la edad del doctor: ");
                    doc1.setEdad(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese la cedula del doctor: ");
                    doc1.setCedula(sc.nextLine());
                    System.out.println("Ingrese la direccion del doctor: ");
                    doc1.setDireccion(sc.nextLine());
                    
                    System.out.println("Ingrese el numero de registro profesional: ");
                    doc1.setNombredoc(sc.nextLine());
                    System.out.println("Ingrese la especialidad del doctor: ");
                    doc1.setEspecialidad(sc.nextLine());
                    System.out.println("Ingrese el contacto del doctor: ");
                    doc1.setContacto(sc.nextLine());
                    
                    System.out.println("Doctor Ingresado con exito!!");
                    
                    break;
                    
                case 3: 
                    
                    pa1.mostrarPersona();
                    doc1.mostrarPersona();
                    break;
                    
                case 4: 
                    System.out.println("Cerrando sistema hospitalario........");
                    break; 
                    
                default: 
                     System.out.println("Opcion no valida!!!! ");
            }
        }while(op!=4);
        
    }
    
}