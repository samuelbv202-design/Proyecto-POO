/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.poo.principiooc;

import java.util.ArrayList;
import java.util.List;

public class PrincipioOC {
    public static void main(String[] args) {

        List<Figura> figuras = new ArrayList<>();

        figuras.add(new Rectangulo(4, 6));
        figuras.add(new Circulo(3));
        figuras.add(new Triangulo(5, 2));

        CalculadoraDeAreas calculadora = new CalculadoraDeAreas(figuras);

        System.out.println("Area total: " + calculadora.calcular());
    }
}