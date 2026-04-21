package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.IniciarPartidaRequest;
import com.example.demo.entity.Partida;
import com.example.demo.entity.Tiro;
import com.example.demo.service.CasinoService;

@RestController
@RequestMapping("/api")
public class PartidaController {
    private final CasinoService casinoService;

    public PartidaController(CasinoService casinoService) {
        this.casinoService = casinoService;
    }

    @PostMapping("/jugadores/{jugadorId}/partidas")
    public Partida iniciarPartida(@PathVariable Long jugadorId,
                                  @RequestBody IniciarPartidaRequest request) {
        return casinoService.iniciarPartida(jugadorId, request.getApuesta());
    }

    @PostMapping("/partidas/{partidaId}/tiros")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return casinoService.realizarTiro(partidaId);
    }

    @PatchMapping("/partidas/{partidaId}/finalizar")
    public Partida finalizarPartidaManual(@PathVariable Long partidaId) {
        return casinoService.finalizarPartidaManual(partidaId);
    }

    @GetMapping("/jugadores/{jugadorId}/partidas")
    public List<Partida> obtenerHistorialPartidas(@PathVariable Long jugadorId) {
        return casinoService.obtenerHistorialPartidas(jugadorId);
    }
}
