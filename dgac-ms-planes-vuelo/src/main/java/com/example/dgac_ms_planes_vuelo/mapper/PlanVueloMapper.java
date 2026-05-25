package com.example.dgac_ms_planes_vuelo.mapper;

import com.example.dgac_ms_planes_vuelo.dto.PlanVueloDTO;
import com.example.dgac_ms_planes_vuelo.model.PlanVuelo;

public class PlanVueloMapper {

    public static PlanVueloDTO toDTO(PlanVuelo plan) {
        if (plan == null) {
            return null;
        }
        PlanVueloDTO dto = new PlanVueloDTO();
        dto.setId(plan.getId());
        dto.setUbicacion(plan.getUbicacion());
        dto.setAltitudMaxima(plan.getAltitudMaxima());
        dto.setFechaVuelo(plan.getFechaVuelo());
        dto.setEstado(plan.getEstado());
        dto.setPilotoId(plan.getPilotoId());
        dto.setDroneId(plan.getDroneId());
        dto.setEmpresaMandanteId(plan.getEmpresaMandanteId());
        dto.setEmpresaProveedoraId(plan.getEmpresaProveedoraId());
        return dto;
    }

    public static PlanVuelo toEntity(PlanVueloDTO dto) {
        if (dto == null) {
            return null;
        }
        PlanVuelo plan = new PlanVuelo();
        plan.setId(dto.getId());
        plan.setUbicacion(dto.getUbicacion());
        plan.setAltitudMaxima(dto.getAltitudMaxima());
        plan.setFechaVuelo(dto.getFechaVuelo());
        plan.setEstado(dto.getEstado());
        plan.setPilotoId(dto.getPilotoId());
        plan.setDroneId(dto.getDroneId());
        plan.setEmpresaMandanteId(dto.getEmpresaMandanteId());
        plan.setEmpresaProveedoraId(dto.getEmpresaProveedoraId());
        return plan;
    }
}

