/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.gestionestudiantes.Controlador;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.poo.gestionestudiantes.Modelo.Estudiante;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

/**
 *
 * @author HP-i7
 */
public class EstudianteControlador {
    public List<Estudiante> Listar(){
    List<Estudiante> listaEstudiantes=new ArrayList<>();
    try (MongoClient mongoClient = new MongoClient("localhost",27017))
        {
            MongoDatabase orderDatabase = mongoClient.getDatabase("Gestion");
            MongoCollection<Document> coleccionEstudiante = orderDatabase.getCollection("Estudiantes");
            
            for (Document doc: coleccionEstudiante.find()){
                Estudiante e= new Estudiante(
                doc.getInteger("ID"),
                doc.getString("Nombre"),
                doc.getString("Apellido"),
                doc.getString("Email"),
                doc.getInteger("Edad"),
                doc.getString("Carrera"));
                listaEstudiantes.add(e);
            }
        }
        catch (Exception exe)
        {
            exe.printStackTrace();
        }
        return listaEstudiantes;
    }
    
    public void Crear(Estudiante estudiante){
        try (MongoClient mongoClient = new MongoClient("localhost",27017))
        {
            MongoDatabase orderDatabase = mongoClient.getDatabase("Gestion");
            MongoCollection<Document> coleccionEstudiante = orderDatabase.getCollection("Estudiantes");
            //Crear un nuevo documento
            Document docEstudiantes = new Document("ID",estudiante.getID())
                    .append("Nombre", estudiante.getNombre())
                    .append("Apellido", estudiante.getApellido())
                    .append("Email", estudiante.getEmail())
                    .append("Edad", estudiante.getEdad())
                    .append("Carrera", estudiante.getCarrera());
            //Inserta el documento estudiante en la coleccion
            coleccionEstudiante.insertOne(docEstudiantes);
            System.out.println("Documento insertado exitosamente");
        }
        catch (Exception exe)
        {
            exe.printStackTrace();
        }
    }
    
    
    public void Eliminar(int ID)
    {
        try (MongoClient mongoClient = new MongoClient("localhost",27017))
        {
            MongoDatabase orderDatabase = mongoClient.getDatabase("Gestion");
            System.out.println("Nombre de base de datos"+ orderDatabase.getName());
            
            MongoCollection<Document> productCollection = orderDatabase.getCollection("Estudiantes");
            System.out.println("Coleccion de Empleados consultada correctamente");
            
            Document docEstudiantes = new Document("ID",ID);
            
            productCollection.deleteOne(docEstudiantes);
            System.out.println("Documento eliminado exitosamente");
        }
        catch (Exception exe)
        {
            exe.printStackTrace();
        }
    }
}
