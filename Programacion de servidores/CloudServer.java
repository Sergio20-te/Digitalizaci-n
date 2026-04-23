package com.ejemplo;

import java.util.ArrayList;

public class CloudServer {

    private ArrayList<SensorData> datos = new ArrayList<>();

    public void guardarDatos(ArrayList<SensorData> lote) {
        datos.addAll(lote);
        System.out.println("Cloud recibe lote de " + lote.size() + " datos");
    }

    public void mostrarResumen() {

        System.out.println("\n===== RESUMEN FINAL =====");
        System.out.println("Total datos guardados: " + datos.size());

        for (SensorData dato : datos) {
            System.out.println(dato);
        }
    }
}