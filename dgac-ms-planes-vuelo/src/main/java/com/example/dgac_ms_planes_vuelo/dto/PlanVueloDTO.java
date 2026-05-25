package com.example.dgac_ms_planes_vuelo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class PlanVueloDTO {

    private Long id;

    @NotBlank(message = "La ubicación es obligatoria")
    private String ubicacion;

    @NotNull(message = "La altitud máxima es obligatoria")
    private Double altitudMaxima;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fechaVuelo;

    private String estado;

    private Long pilotoId;

    private Long droneId;

    private Long empresaMandanteId;

    private Long empresaProveedoraId;

    public PlanVueloDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public Double getAltitudMaxima() {
        return altitudMaxima;
    }

    public LocalDate getFechaVuelo() {
        return fechaVuelo;
    }

    public String getEstado() {
        return estado;
    }

    public Long getPilotoId() {
        return pilotoId;
    }

    public Long getDroneId() {
        return droneId;
    }

    public Long getEmpresaMandanteId() {
        return empresaMandanteId;
    }

    public Long getEmpresaProveedoraId() {
        return empresaProveedoraId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setAltitudMaxima(Double altitudMaxima) {
        this.altitudMaxima = altitudMaxima;
    }

    public void setFechaVuelo(LocalDate fechaVuelo) {
        this.fechaVuelo = fechaVuelo;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setPilotoId(Long pilotoId) {
        this.pilotoId = pilotoId;
    }

    public void setDroneId(Long droneId) {
        this.droneId = droneId;
    }

    public void setEmpresaMandanteId(Long empresaMandanteId) {
        this.empresaMandanteId = empresaMandanteId;
    }

    public void setEmpresaProveedoraId(Long empresaProveedoraId) {
        this.empresaProveedoraId = empresaProveedoraId;
    }
}

