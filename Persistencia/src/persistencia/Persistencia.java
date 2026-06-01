/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package persistencia;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;


public class Persistencia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n;
        Estudiante est1 = new Estudiante("Juan", 20);
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        int op;
        do {
            System.out.println("----MENU----");
            System.out.println("1. Registrar Estudiantes");
            System.out.println("2. Escribir en Archivo");
            System.out.println("3. Leer Archivo");
            System.out.println("4. Salir");
            System.out.println("Ingrese una opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            
            switch(op) {
                case 1:
                    System.out.println("Ingrese el numero de estudiantes: ");
                    n = sc.nextInt();
                    sc.nextLine();
                    
                    for(int i = 0; i<n; i++){
                        System.out.println("Ingrese nombre:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        estudiantes.add(new Estudiante(nombre,edad));
                    }
                    break;
                    
                case 2:
                    //ESCRIBIR EN ARCHIVO
                    try{
                        BufferedWriter bw= new BufferedWriter(new FileWriter("Estudiantes.txt"));
                        //bw.write(est1.getNombre() +  "-" + est1.getEdad());
                        //Recorrido Arraylist
                    
                        for(Estudiante e: estudiantes){
                            bw.write(e.getNombre() + " - " + e.getEdad());
                            bw.newLine();
                        }
                        bw.close();
                        System.out.println("Datos guardados.");
                        
                    }catch(IOException e){
                        System.out.println("Error al guardar un archivo!!");
                    }
                    break;
                    
                case 3:
                    //LEER EN ARCHIVO
                    try{ 
                        BufferedReader br = new BufferedReader(new FileReader("Estudiantes.txt"));
                        String linea;
                        System.out.println("Datos leidos del archivo");
                        while((linea = br.readLine())!=null){
                            System.out.println(linea);
                        }
                        br.close();
                    }catch(IOException e){
                        System.out.println("Error al leer un archivo!!");
                    }
                    break;
                    
                case 4:
                    System.out.println("Saliendo...");
                    break;
                    
                default:
                    System.out.println("Opcion no valida!!");
            }
        } while(op != 4);
        
        sc.close();
    } 
}