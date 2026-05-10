package com.arquitectura.backend.Dtos;

public class PromedioClimaDto {

    private double temperaturaPromedio;
    private double humedadPromedio;
    private double vientoPromedio;

    public double getTemperaturaPromedio() {
        return temperaturaPromedio;
    }

    public void setTemperaturaPromedio(double temperaturaPromedio) {
        this.temperaturaPromedio = temperaturaPromedio;
    }

    public double getHumedadPromedio() {
        return humedadPromedio;
    }

    public void setHumedadPromedio(double humedadPromedio) {
        this.humedadPromedio = humedadPromedio;
    }

    public double getVientoPromedio() {
        return vientoPromedio;
    }

    public void setVientoPromedio(double vientoPromedio) {
        this.vientoPromedio = vientoPromedio;
    }
}
