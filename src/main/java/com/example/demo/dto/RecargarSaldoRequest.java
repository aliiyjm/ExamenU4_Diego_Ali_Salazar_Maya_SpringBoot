package com.example.demo.dto;

public class RecargarSaldoRequest {
    private double monto;

    public RecargarSaldoRequest() {}

    public RecargarSaldoRequest(double monto) {
        this.monto = monto;
    }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
}
