package com.example.dgac_ms_planes_vuelo.controller;

import com.example.dgac_ms_planes_vuelo.dto.PlanVueloDTO;
import com.example.dgac_ms_planes_vuelo.service.PlanVueloService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planes-vuelo")
public class PlanVueloController {

    @Autowired
    private PlanVueloService service;

    @GetMapping
    public ResponseEntity<List<PlanVueloDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<PlanVueloDTO> guardar(
            @Valid @RequestBody PlanVueloDTO dto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.guardar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanVueloDTO> buscar(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.buscar(id));
    }
}

