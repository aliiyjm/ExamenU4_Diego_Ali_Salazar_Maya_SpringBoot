package com.example.demo.service;

import com.example.demo.entity.Estado;
import com.example.demo.entity.Jugador;
import com.example.demo.entity.Partida;
import com.example.demo.entity.Tiro;
import com.example.demo.repository.JugadorRepository;
import com.example.demo.repository.PartidaRepository;
import com.example.demo.repository.TiroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class CasinoService {
    private final JugadorRepository jugadorRepository;
    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;
    private final Random random = new Random();

    public CasinoService(JugadorRepository jugadorRepository,
                         PartidaRepository partidaRepository,
                         TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    @Transactional
    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        if (apuesta <= 0) {
            throw new IllegalArgumentException("La apuesta debe ser mayor a 0");
        }

        Jugador jugador = buscarJugador(jugadorId);

        if (!jugador.isActivo()) {
            throw new IllegalArgumentException("El jugador no esta activo");
        }

        if (jugador.getSaldo() < apuesta) {
            throw new IllegalArgumentException("El jugador no tiene saldo suficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);

        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(Estado.EN_JUEGO);
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);

        jugadorRepository.save(jugador);
        return partidaRepository.save(partida);
    }

    @Transactional
    public Tiro realizarTiro(Long partidaId) {
        Partida partida = buscarPartida(partidaId);

        if (partida.getEstado() != Estado.EN_JUEGO) {
            throw new IllegalArgumentException("La partida no esta en juego");
        }

        int valorDado1 = random.nextInt(6) + 1;
        int valorDado2 = random.nextInt(6) + 1;
        int suma = valorDado1 + valorDado2;

        boolean esGanador = suma == 7 || suma == 11;
        boolean esPerdedor = suma == 2 || suma == 3 || suma == 12;

        if (esGanador) {
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            partida.setEstado(Estado.FINALIZADA);
            jugadorRepository.save(jugador);
        } else if (esPerdedor) {
            partida.setEstado(Estado.FINALIZADA);
        }

        partidaRepository.save(partida);

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(valorDado1);
        tiro.setValorDado2(valorDado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(esGanador);

        return tiroRepository.save(tiro);
    }

    @Transactional
    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = buscarPartida(partidaId);
        partida.setEstado(Estado.FINALIZADA);
        return partidaRepository.save(partida);
    }

    @Transactional
    public Jugador recargarSaldo(Long jugadorId, double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }

        Jugador jugador = buscarJugador(jugadorId);
        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }

    public List<Partida> obtenerHistorialPartidas(Long jugadorId) {
        if (!jugadorRepository.existsById(jugadorId)) {
            throw new EntityNotFoundException("Jugador no encontrado");
        }

        return partidaRepository.findByJugadorId(jugadorId);
    }

    private Jugador buscarJugador(Long jugadorId) {
        return jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new EntityNotFoundException("Jugador no encontrado"));
    }

    private Partida buscarPartida(Long partidaId) {
        return partidaRepository.findById(partidaId)
                .orElseThrow(() -> new EntityNotFoundException("Partida no encontrada"));
    }
}
