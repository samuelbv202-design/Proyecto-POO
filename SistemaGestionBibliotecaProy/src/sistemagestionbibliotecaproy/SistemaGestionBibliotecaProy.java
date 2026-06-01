/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemagestionbibliotecaproy;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class SistemaGestionBibliotecaProy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        ArrayList<Prestamo> historialPrestamos = new ArrayList<>();
        int op; 
        do{
            System.out.println("----BIENVENIDOS AL SISTEMA DE GESTION BIBLIOTECARIO ----");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Registrar Profesor");
        System.out.println("3. Agregar Material");
        System.out.println("4. Mostrar Usuarios");
        System.out.println("5. Mostrar Materiales");
        System.out.println("6. Solicitar Prestamos");
        System.out.println("7. Devolver Prestamos ");
        System.out.println("8. Mostrar Prestamos");
        System.out.println("9.Salir");
        System.out.println("\nIngrese una opcion: ");
        op=sc.nextInt();
        sc.nextLine();
        
        switch(op){
            case 1: 
                int ne;
                
                System.out.println("Cuantos estudiantes desea ingresar? ");
                ne = sc.nextInt();
                sc.nextLine();
                
                for(int i=0 ; i<ne ; i++){
                    Estudiante est = new Estudiante();
                System.out.println("Ingrese los nombres: ");
                est.setNombres(sc.nextLine());
                System.out.println("Ingrese la cedula: ");
                est.setCedula(sc.nextLine());
                System.out.println("Ingrese la edad: ");
                est.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion: ");
                est.setDireccionDomicilio(sc.nextLine());
                System.out.println("Ingrese la id: ");
                est.setId(sc.nextInt());
                sc.nextLine();
                
                System.out.println("Ingrese la carrera: ");
                est.setCarrera(sc.nextLine());
                System.out.println("Ingrese el semestre del estudiante: ");
                est.setSemestre(sc.nextInt());
                sc.nextLine();
                
                biblioteca.agregarUsuario(est);
                System.out.println("Estudiante registrado con exito!!!");
                }
                break;
            case 2: 
                int np;
                System.out.println("Cuantos profesores desea registrar? ");
                np = sc.nextInt();
                sc.nextLine();
                
                for(int i=0; i<np ; i++){
                    Docente doc = new Docente();
                System.out.println("Ingrese los nombres: ");
                doc.setNombres(sc.nextLine());
                System.out.println("Ingrese la cedula: ");
                doc.setCedula(sc.nextLine());
                System.out.println("Ingrese la edad: ");
                doc.setEdad(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese la direccion: ");
                doc.setDireccionDomicilio(sc.nextLine());
                System.out.println("Ingrese la id: ");
                doc.setId(sc.nextInt());
                sc.nextLine();
            
                System.out.println("Ingrese el departamento: ");
                doc.setDepartamento(sc.nextLine());
                System.out.println("Ingrese la especialidad: ");
                doc.setEspecialidad(sc.nextLine());
                
                biblioteca.agregarUsuario(doc);
                System.out.println("Profesor registrado con exito!!");
                }
                break;
                
            case 3: 
                int opl;
               do{
                    System.out.println("----OPCIONES DE MATERIAL ----");
                   System.out.println("1. Registrar Revista");
                   System.out.println("2. Registrar Libro");
                   System.out.println("3. Registrar Tesis");
                   System.out.println("4. Salir al menu principal.......");
                   opl=sc.nextInt();
                   sc.nextLine();
                   
                   switch(opl){
                       case 1: 
                           int nr;
                        System.out.println("Cuantas revistas desea ingresar? ");
                        nr = sc.nextInt();
                        sc.nextLine();
                
                    for(int i=0 ; i<nr ; i++){
                    Revista rev = new Revista();
                    System.out.println("Ingrese el Titulo: ");
                    rev.setTitulo(sc.nextLine());
                    System.out.println("Ingrese el Autor: ");
                    rev.setAutor(sc.nextLine());
                    System.out.println("Ingrese el Anio de publicacion: ");
                    rev.setAnioPublicacion(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el codigo: ");
                    rev.setCodigo(sc.nextLine());
                    
                    System.out.println("Ingrese la categoria: ");
                    rev.setCategoria(sc.nextLine());
                    System.out.println("Ingrese el numero de edicion: ");
                    rev.setNumeroEdicion(sc.nextInt());
                    sc.nextLine();
                    
                    biblioteca.agregarMaterial(rev);
                    System.out.println("Revista agregada con exito!!!");
                }
                break;
                           
                       case 2: 
                           int nl;
                        System.out.println("Cuantos libros desea ingresar? ");
                        nl = sc.nextInt();
                        sc.nextLine();
                
                    for(int i=0 ; i<nl ; i++){
                    Libro lib1 = new Libro();
                    System.out.println("Ingrese el Titulo: ");
                    lib1.setTitulo(sc.nextLine());
                    System.out.println("Ingrese el Autor: ");
                    lib1.setAutor(sc.nextLine());
                    System.out.println("Ingrese el Anio de publicacion: ");
                    lib1.setAnioPublicacion(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el codigo: ");
                    lib1.setCodigo(sc.nextLine());
                    
                    System.out.println("Ingrese el genero del libro:  ");
                    lib1.setGenero(sc.nextLine());
                    System.out.println("Ingrese el numero de paginas: ");
                    lib1.setNumeroPaginas(sc.nextInt());
                    sc.nextLine();
                    
                    biblioteca.agregarMaterial(lib1);
                    System.out.println("Libro agregada con exito!!!");
                }
                break; 
                
                       case 3: 
                           int nt;
                        System.out.println("Cuantas tesis desea ingresar? ");
                        nt = sc.nextInt();
                        sc.nextLine();
                
                    for(int i=0 ; i<nt ; i++){
                    Tesis te = new Tesis();
                    System.out.println("Ingrese el Titulo: ");
                    te.setTitulo(sc.nextLine());
                    System.out.println("Ingrese el Autor: ");
                    te.setAutor(sc.nextLine());
                    System.out.println("Ingrese el Anio de publicacion: ");
                    te.setAnioPublicacion(sc.nextInt());
                    sc.nextLine();
                    System.out.println("Ingrese el codigo: ");
                    te.setCodigo(sc.nextLine());
                    
                    System.out.println("Ingrese el tema de la tesis: ");
                    te.setTema(sc.nextLine());
                    System.out.println("Ingrese el departamento de la tesis: ");
                    te.setDepartamento(sc.nextLine());
                    
                    biblioteca.agregarMaterial(te);
                        System.out.println("Tesis agregada con exito!!!");
                }
                break;
                       case 4: 
                            System.out.println("Regresando el menu principal........");
                    break; 
                    
                default: 
                     System.out.println("Opcion no valida!!!! ");
                           break; 
                   }
               }while(op!=3);
                break;
            case 4: 
                biblioteca.mostrarUsuarios();
                break;
            
            case 5: 
                biblioteca.mostrarMateriales();
                break;
            case 6: 
          System.out.println("\n---- SOLICITAR PRESTAMO ----");
                    if (biblioteca.getListaUsuarios().isEmpty() || biblioteca.getListaMateriales().isEmpty()) {
                        System.out.println("Error: Debe registrar al menos un usuario y un material primero.");
                        break;
                    }
                    System.out.print("Ingrese el ID del usuario: ");
                    int idBuscado = sc.nextInt();
                    sc.nextLine();
                    
                    Usuario usPrestamo = null;
                    for (Usuario u : biblioteca.getListaUsuarios()) {
                        if (u.getId() == idBuscado) {
                            usPrestamo = u;
                            break;
                        }
                    }
                    
                    if (usPrestamo == null) {
                        System.out.println("Error: Usuario no registrado en el sistema.");
                        break;
                    }
                    
                    System.out.print("Ingrese el codigo del material (Libro/Revista): ");
                    String codBuscado = sc.nextLine();
                    
                    MaterialBiblioteca matPrestamo = null;
                    for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                        if (m.getCodigo().equalsIgnoreCase(codBuscado)) {
                            matPrestamo = m;
                            break;
                        }
                    }
                    
                    if (matPrestamo == null) {
                        System.out.println("Error: El codigo de material no existe.");
                        break;
                    }
                    
                    if (!(matPrestamo instanceof IPrestamo)) {
                        System.out.println("Error: Las Tesis son de consulta interna y no se pueden prestar.");
                        break;
                    }
                    
                    try {
                        ((IPrestamo) matPrestamo).prestar();
                        
                        Prestamo p = new Prestamo();
                        p.setUsuario(usPrestamo);
                        p.setMaterial(matPrestamo);
                        p.setFechaPrestamo(LocalDate.now());
                        p.setFechaDevolucion(LocalDate.now().plusDays(7)); // Límite estándar de 7 días
                        p.setMulta(0.0);
                        
                        biblioteca.getListaPrestamos().add(p);
                        historialPrestamos.add(p);
                        
                        System.out.println("¡Prestamo procesado con exito para: " + usPrestamo.getNombres() + "!");
                    } catch (Exception e) {
                        System.out.println("No se pudo realizar: " + e.getMessage());
                    }
                break; 
            case 7:
               System.out.println("\n---- DEVOLVER PRESTAMO ----");
                    if (biblioteca.getListaPrestamos().isEmpty()) {
                        System.out.println("No hay prestamos registrados como activos actualmente.");
                        break;
                    }
                    
                    System.out.print("Ingrese el codigo del material que se va a devolver: ");
                    String codDevolucion = sc.nextLine();
                    
                    try {
                        Prestamo prestamoEncontrado = null;
                        for (Prestamo p : biblioteca.getListaPrestamos()) {
                            if (p.getMaterial().getCodigo().equalsIgnoreCase(codDevolucion)) {
                                prestamoEncontrado = p;
                                break;
                            }
                        }
                        
                        if (prestamoEncontrado != null && prestamoEncontrado.getMaterial() instanceof IPrestamo) {
                            ((IPrestamo) prestamoEncontrado.getMaterial()).devolver();
                        }
                        
                        biblioteca.devolverMaterial(codDevolucion);
                        
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                break; 
            case 8: 
                    System.out.println("------REPORTE GENERAL DE PRESTAMOS--------");;
                    if (historialPrestamos.isEmpty()) {
                        System.out.println(" No se registran transacciones ");
                    } else {
                        for (Prestamo p : historialPrestamos) {
                            String estado = p.getMaterial().isDisponible() ? "DEVUELTO / COMPLETADO" : "ACTIVO";
                            System.out.println("    - [" + estado + "] " + p.getUsuario().getNombres() + 
                                               " se llevo: '" + p.getMaterial().getTitulo() + "'");
                        }
                    }
                break; 
            case 9:
                    System.out.println("Cerrando sistema de gestion bibliotecaria........");
                    break; 
                    
                default: 
                     System.out.println("Opcion no valida!!!! ");
                    break;
        }
        }while(op!=9);
    }
  }