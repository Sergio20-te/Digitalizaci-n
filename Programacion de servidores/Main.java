package com.ejemplo;

public class Main {

    public static void main(String[] args) {

        CloudServer cloud = new CloudServer();

        FogNode[] fogs = new FogNode[5];
        EdgeNode[][] edges = new EdgeNode[5][5];

        for (int i = 0; i < 5; i++) {

            fogs[i] = new FogNode(i + 1, cloud);

            for (int j = 0; j < 5; j++) {
                edges[i][j] = new EdgeNode(j + 1, fogs[i]);
            }
        }

        while (FogNode.sistemaActivo()) {

            for (int i = 0; i < 5 && FogNode.sistemaActivo(); i++) {

                for (int j = 0; j < 5 && FogNode.sistemaActivo(); j++) {

                    System.out.println("\nFog " + (i + 1) + " - Edge " + (j + 1));
                    edges[i][j].enviarDato();
                }
            }
        }

        for (FogNode fog : fogs) {
            fog.vaciarPendientes();
        }

        cloud.mostrarResumen();
    }
}