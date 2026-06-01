/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionbibliotecaproy;

import java.util.ArrayList;

/**
 *
 * @author PROFESIONAL
 */
public class Biblioteca {
    private ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    private ArrayList<MaterialBiblioteca> listaMateriales = new ArrayList<>();
    private ArrayList<Prestamo> listaPrestamos = new ArrayList<>();

    public Biblioteca() {
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(ArrayList<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public ArrayList<MaterialBiblioteca> getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(ArrayList<MaterialBiblioteca> listaMateriales) {
        this.listaMateriales = listaMateriales;
    }

    public ArrayList<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }

    public void setListaPrestamos(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }
    
    public void agregarUsuario(Usuario u){
        listaUsuarios.add(u);
        System.out.println("Usuario " + u.getNombres() + " agregado correctamente.");
    }
    public void agregarMaterial(MaterialBiblioteca m){
        listaMateriales.add(m);
        System.out.println("Material '" + m.getTitulo() + "' agregado a la biblioteca.");
    }
    
    public void devolverMaterial(String codigoMaterial) throws Exception {
        Prestamo prestamoEncontrado = null;
        for (Prestamo p : listaPrestamos) {
            if (p.getMaterial().getCodigo().equals(codigoMaterial)) {
                prestamoEncontrado = p;
                break;
            }
        }

        if (prestamoEncontrado == null) {
            throw new Exception("Error: No se encontro el material en los prestamos activos.");
        }

        prestamoEncontrado.getMaterial().setDisponible(true);
        listaPrestamos.remove(prestamoEncontrado);
        System.out.println("Devolucion procesada con exito.");
    }
    public void mostrarUsuarios() {
        System.out.println("\n--- Lista de Usuarios ---");
        for (Usuario u : listaUsuarios) {
            System.out.println("ID: " + u.getId() + " | Nombre: " + u.getNombres());
        }
    }
    public void mostrarMateriales(){
        System.out.println("\n--- Lista de Materiales ---");
        for (MaterialBiblioteca m : listaMateriales) {
            m.mostrarInformacion();
            System.out.println("Estado: " + (m.isDisponible() ? "Disponible" : "Prestado"));
        }
    }
    public void mostrarPrestamos(){
        System.out.println("\n--- Lista de Prestamos ---");
        for (Prestamo p : listaPrestamos) {
            System.out.println("Usuario: " + p.getUsuario().getNombres() + 
                               " | Material: " + p.getMaterial().getTitulo());
        }
    }

}