/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.cafeteriabravo.Modelo;

/**
 *
 * @author PROFESIONAL
 */
import com.mongodb.MongoClient; 
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConexionMongo {
    private MongoCollection<Document> coleccion;

    public ConexionMongo() {
        try {
            MongoClient mongoClient = new MongoClient("localhost", 27017);
            // Cambiamos el nombre de la BD para la Cafetería
            MongoDatabase db = mongoClient.getDatabase("CafeteriaDB");
            coleccion = db.getCollection("Productos");
            System.out.println("Conexión Cafetería Exitosa");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void insertar(Producto p) {
        if (coleccion != null) {
            Document doc = new Document("id", p.getId())
                            .append("nombre", p.getNombre())
                            .append("precio", p.getPrecio());
            coleccion.insertOne(doc);
        }
    }
}