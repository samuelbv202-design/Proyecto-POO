/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

/**
 *
 * @author PROFESIONAL
 */
public class Tesis extends MaterialBiblioteca {
    private String tema;
    private String departamento;

    public Tesis() {
    }

    public Tesis(String tema, String departamento) {
        this.tema = tema;
        this.departamento = departamento;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
     @Override
    public void mostrarLibro() {
        super.mostrarLibro(); 
        System.out.println("----DATOS REVISTA----");
        System.out.println("Tema: " +tema);
        System.out.println("Departamento: " + departamento);
    }
    

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.5;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("TESIS [" + getCodigo() + "] " + getTitulo() + " | Tema: " + tema + " | Depto: " + departamento);
    }
   
}