package com.ejemplo;

import java.util.Random;

public class EdgeNode {

    private int numeroEdge;
    private FogNode fog;
    private Random random = new Random();

    public EdgeNode(int numeroEdge, FogNode fog) {
        this.numeroEdge = numeroEdge;
        this.fog = fog;
    }

    public void enviarDato() {

        double temperatura = 15 + random.nextDouble() * 25;

        temperatura = Math.round(temperatura * 100.0) / 100.0;

        SensorData dato = new SensorData(
                "Edge " + numeroEdge,
                temperatura
        );

        System.out.println("Edge " + numeroEdge + " envía -> " + dato);

        fog.procesarDato(dato);
    }
}