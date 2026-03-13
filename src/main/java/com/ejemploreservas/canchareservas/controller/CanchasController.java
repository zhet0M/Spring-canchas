package com.ejemploreservas.canchareservas.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemploreservas.canchareservas.model.Cancha;

@RestController
@RequestMapping("/canchas")
public class CanchasController {

    private final List<Cancha> listaCanchas = new ArrayList<>();

    public CanchasController() {
        listaCanchas.add(new Cancha(1L, "Cancha Cordillera", "Fútbol", 15000L));
        listaCanchas.add(new Cancha(2L, "Cancha Los Andes", "basketball", 18000L));
    }

    @GetMapping
    public List<Cancha> listarCanchas() {
        return listaCanchas;
    }

    @GetMapping("/{id}")
    public Cancha obtenerPorId(@PathVariable Long id) {
        return listaCanchas.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Cancha guardarCancha(@RequestBody Cancha nuevaCancha) {
        Long nuevoId = (long) (listaCanchas.size() + 1);
        nuevaCancha.setId(nuevoId);
        listaCanchas.add(nuevaCancha);
        return nuevaCancha;
    }
}