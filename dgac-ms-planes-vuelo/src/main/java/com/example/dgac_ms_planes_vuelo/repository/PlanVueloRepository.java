package com.example.dgac_ms_planes_vuelo.repository;

import com.example.dgac_ms_planes_vuelo.model.PlanVuelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanVueloRepository
        extends JpaRepository<PlanVuelo, Long> {

    List<PlanVuelo> findByEstado(String estado);

    List<PlanVuelo> findByPilotoId(Long pilotoId);
}

