/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.productoscombos.Modelo;

/**
 *
 * @author PROFESIONAL
 */
import com.mongodb.MongoClient; 
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConexionMongo {
    private MongoDatabase db;

    public ConexionMongo() {
        try {
            MongoClient client = new MongoClient("localhost", 27017);
            db = client.getDatabase("CafeteriaFinalESPE");
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void guardar(String coleccion, Document doc) {
        if (db != null) db.getCollection(coleccion).insertOne(doc);
    }
}