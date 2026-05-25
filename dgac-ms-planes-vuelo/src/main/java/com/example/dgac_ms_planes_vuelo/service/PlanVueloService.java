package com.example.dgac_ms_planes_vuelo.service;

import com.example.dgac_ms_planes_vuelo.dto.PlanVueloDTO;
import com.example.dgac_ms_planes_vuelo.exception.RecursoNoEncontradoException;
import com.example.dgac_ms_planes_vuelo.mapper.PlanVueloMapper;
import com.example.dgac_ms_planes_vuelo.model.PlanVuelo;
import com.example.dgac_ms_planes_vuelo.repository.PlanVueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanVueloService {

    private final PlanVueloRepository repository;

    @Autowired
    public PlanVueloService(PlanVueloRepository repository) {
        this.repository = repository;
    }

    public List<PlanVueloDTO> listar() {
        return repository.findAll()
                .stream()
                .map(PlanVueloMapper::toDTO)
                .toList();
    }

    public PlanVueloDTO guardar(PlanVueloDTO dto) {
        PlanVuelo plan = PlanVueloMapper.toEntity(dto);
        return PlanVueloMapper.toDTO(repository.save(plan));
    }

    public PlanVueloDTO buscar(Long id) {
        PlanVuelo plan = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Plan de vuelo no encontrado"));
        return PlanVueloMapper.toDTO(plan);
    }
}

