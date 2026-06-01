/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.principiosid;

/**
 *
 * @author PROFESIONAL
 */
public class PrincipiosID {

    public static void main(String[] args) {

        GeneradorReportes reporteWord = new GeneradorReportesWord();
        GeneradorReportes reportePDF = new GeneradorReportesPDF();
        GeneradorReportes reporteExcel = new GeneradorReportesExcel();

        GeneradorDeReportes r1 = new GeneradorDeReportes(reporteWord);
        r1.generarReporte();

        GeneradorDeReportes r2 = new GeneradorDeReportes(reportePDF);
        r2.generarReporte();

        GeneradorDeReportes r3 = new GeneradorDeReportes(reporteExcel);
        r3.generarReporte();
    }
}