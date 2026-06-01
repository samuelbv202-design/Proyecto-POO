/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlentrenamiento;

/**
 *
 * @author PROFESIONAL
 */
public class Atleta {
  //Atributos   
    String nombreAtleta,disciplina;
    int pesoMaximo1,pesoMaximo2,pesoMaximo3;

    public Atleta(String nombreAtleta, String disciplina, int pesoMaximo1, int pesoMaximo2, int pesoMaximo3) {
        this.nombreAtleta = nombreAtleta;
        this.disciplina = disciplina;
        this.pesoMaximo1 = pesoMaximo1;
        this.pesoMaximo2 = pesoMaximo2;
        this.pesoMaximo3 = pesoMaximo3;
    }

    public Atleta() {
    }

    public String getNombreAtleta() {
        return nombreAtleta;
    }

    public void setNombreAtleta(String nombreAtleta) {
        this.nombreAtleta = nombreAtleta;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getPesoMaximo1() {
        return pesoMaximo1;
    }

    public void setPesoMaximo1(int pesoMaximo1) {
        this.pesoMaximo1 = pesoMaximo1;
    }

    public int getPesoMaximo2() {
        return pesoMaximo2;
    }

    public void setPesoMaximo2(int pesoMaximo2) {
        this.pesoMaximo2 = pesoMaximo2;
    }

    public int getPesoMaximo3() {
        return pesoMaximo3;
    }

    public void setPesoMaximo3(int pesoMaximo3) {
        this.pesoMaximo3 = pesoMaximo3;
    }
    
    
    
    
    //Metodos
    public double calcularTotalLevantado(){
        if (pesoMaximo1>0 && pesoMaximo2>0 && pesoMaximo3>0) {
            return  pesoMaximo1 + pesoMaximo2 + pesoMaximo3;
        }else{
            System.out.println("No se pueden ingresar valores negativos");
        }
        return 0;
    }
    public void mostrarProgreso(){
        System.out.println("---Informacion del progreso---");
        System.out.println("Nombre: "+nombreAtleta);
        System.out.println("Disciplina: "+disciplina);
        System.out.println("Total kilos levantados: "+calcularTotalLevantado());
    }
}
