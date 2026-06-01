/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colecciones;

import java.util.ArrayList;

/**
 *
 * @author PROFESIONAL
 */
public class Colecciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> estudiantes = new ArrayList();
        //LinkedList<String> estudiantes = new LinkedList();
        estudiantes.add("Luis");
        estudiantes.add("Juan");
        estudiantes.add("Tilin");
        System.out.println(estudiantes);
        System.out.println(estudiantes.get(1));
        System.out.println(estudiantes.size());
       }
    
}
