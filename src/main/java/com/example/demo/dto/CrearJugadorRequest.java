package com.example.demo.dto;

public class CrearJugadorRequest {
    private String nombre;
    private double saldo;
    private boolean activo = true;

    public CrearJugadorRequest() {}

    public CrearJugadorRequest(String nombre, double saldo, boolean activo) {
        this.nombre = nombre;
        this.saldo = saldo;
        this.activo = activo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
