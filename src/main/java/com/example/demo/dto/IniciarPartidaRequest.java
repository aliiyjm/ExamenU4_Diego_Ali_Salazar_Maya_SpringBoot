package com.example.demo.dto;

public class IniciarPartidaRequest {
    private double apuesta;

    public IniciarPartidaRequest() {}

    public IniciarPartidaRequest(double apuesta) {
        this.apuesta = apuesta;
    }

    public double getApuesta() { return apuesta; }
    public void setApuesta(double apuesta) { this.apuesta = apuesta; }
}