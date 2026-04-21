package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    private double apuesta;

    @JsonIgnore
    @OneToMany(mappedBy = "partida", cascade = CascadeType.ALL)
    private List<Tiro> tiros;

    public Partida() {}

    public Partida(LocalDateTime fecha, Estado estado, Jugador jugador, double apuesta) {
        this.fecha = fecha;
        this.estado = estado;
        this.jugador = jugador;
        this.apuesta = apuesta;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }

    public double getApuesta() { return apuesta; }
    public void setApuesta(double apuesta) { this.apuesta = apuesta; }

    public List<Tiro> getTiros() { return tiros; }
    public void setTiros(List<Tiro> tiros) { this.tiros = tiros; }
}
