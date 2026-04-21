package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CrearJugadorRequest;
import com.example.demo.dto.RecargarSaldoRequest;
import com.example.demo.entity.Jugador;
import com.example.demo.repository.JugadorRepository;
import com.example.demo.service.CasinoService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {
    private final JugadorRepository jugadorRepository;
    private final CasinoService casinoService;

    public JugadorController(JugadorRepository jugadorRepository, CasinoService casinoService) {
        this.jugadorRepository = jugadorRepository;
        this.casinoService = casinoService;
    }

    @GetMapping
    public List<Jugador> listarJugadores() {
        return jugadorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Jugador obtenerJugador(@PathVariable Long id) {
        return jugadorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado"));
    }

    @PostMapping
    public Jugador crearJugador(@RequestBody CrearJugadorRequest request) {
        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (request.getSaldo() < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }

        Jugador jugador = new Jugador();
        jugador.setNombre(request.getNombre());
        jugador.setSaldo(request.getSaldo());
        jugador.setActivo(request.isActivo());
        return jugadorRepository.save(jugador);
    }

    @PatchMapping("/{jugadorId}/recargar")
    public Jugador recargarSaldo(@PathVariable Long jugadorId,
                                 @RequestBody RecargarSaldoRequest request) {
        return casinoService.recargarSaldo(jugadorId, request.getMonto());
    }
}
    