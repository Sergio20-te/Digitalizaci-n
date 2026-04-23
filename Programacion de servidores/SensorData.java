package com.ejemplo;

public class SensorData {

    private final String sensorId;
    private final double temperature;

    public SensorData(String sensorId, double temperature) {
        this.sensorId = sensorId;
        this.temperature = temperature;
    }

    public String getSensorId() {
        return sensorId;
    }

    public double getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return sensorId + " -> " + temperature + " ºC";
    }
}