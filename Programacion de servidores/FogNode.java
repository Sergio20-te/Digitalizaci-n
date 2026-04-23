package com.ejemplo;

import java.util.ArrayList;

public class FogNode {

    private static int contadorAltas = 0;
    private static final int LIMITE = 20;

    private int numeroFog;
    private CloudServer cloud;
    private ArrayList<SensorData> buffer = new ArrayList<>();

    public FogNode(int numeroFog, CloudServer cloud) {
        this.numeroFog = numeroFog;
        this.cloud = cloud;
    }

    public static boolean sistemaActivo() {
        return contadorAltas < LIMITE;
    }

    public void procesarDato(SensorData dato) {

        System.out.println("Fog " + numeroFog + " procesa -> " + dato);

        if (dato.getTemperature() > 30) {
            contadorAltas++;
            System.out.println("Temperatura alta detectada. Total: " + contadorAltas);
        }

        buffer.add(dato);

        if (buffer.size() == 5) {
            enviarLote();
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (contadorAltas >= LIMITE) {
            System.out.println("\nSE HAN DETECTADO 20 TEMPERATURAS ALTAS");
        }
    }

    public void enviarLote() {
        cloud.guardarDatos(new ArrayList<>(buffer));
        buffer.clear();
    }

    public void vaciarPendientes() {
        if (!buffer.isEmpty()) {
            enviarLote();
        }
    }
}