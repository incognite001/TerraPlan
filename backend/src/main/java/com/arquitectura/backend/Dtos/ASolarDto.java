package com.arquitectura.backend.Dtos;

public class ASolarDto
{
    private Double radiacion;
    private String orientacionIdeal;
    private double horassol;
    private String potencial;

    public String getPotencial() {
        return potencial;
    }
    public void setPotencial(String potencial) {
        this.potencial = potencial;
    }
    public Double getRadiacion() {
        return radiacion;
    }

    public void setRadiacion(Double radiacion) {
        this.radiacion = radiacion;
    }

    public String getOrientacionIdeal() {
        return orientacionIdeal;
    }

    public void setOrientacionIdeal(String orientacionIdeal) {
        this.orientacionIdeal = orientacionIdeal;
    }

    public double getHorassol() {
        return horassol;
    }

    public void setHorassol(double horassol) {
        this.horassol = horassol;
    }
}
