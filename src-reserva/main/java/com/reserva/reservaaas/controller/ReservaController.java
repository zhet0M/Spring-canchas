package com.reserva.reservaaas.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reserva.reservaaas.model.Reserva;



@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final List<Reserva> listaReservas = new ArrayList<>();

    public ReservaController() {
        listaReservas.add(new Reserva(1L, 1L, "Ana", "2025-06-20", "10:00", "11:00"));
    }

    @GetMapping
    public List<Reserva> listarTodas() {
        return listaReservas;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerPorId(@PathVariable Long id) {
        return listaReservas.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst()
                .map(reserva -> new ResponseEntity<>(reserva, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/cancha/{canchaId}")
    public List<Reserva> listarPorCancha(@PathVariable Long canchaId) {
        return listaReservas.stream()
                .filter(r -> r.getCanchaId().equals(canchaId))
                .collect(Collectors.toList());
    }
    
    @PostMapping
    public Reserva crearReserva(@RequestBody Reserva nuevaReserva) {
        nuevaReserva.setId((long) (listaReservas.size() + 1));
        listaReservas.add(nuevaReserva);
        return nuevaReserva;
    }
}