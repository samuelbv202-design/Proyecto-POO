/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.controlremoto.Modelo;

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
            // Sintaxis idéntica a tu proyecto GestionProducto
            MongoClient mongoClient = new MongoClient("localhost", 27017);
            MongoDatabase db = mongoClient.getDatabase("ExamenP3");
            coleccion = db.getCollection("LogControl");
            System.out.println("Conexión exitosa a MongoDB");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    public void registrarAccion(String dispositivo, String accion) {
        if (coleccion != null) {
            Document doc = new Document("dispositivo", dispositivo)
                            .append("accion", accion)
                            .append("fecha", new java.util.Date().toString());
            coleccion.insertOne(doc);
        }
    }
}