package com.example.dgac_ms_planes_vuelo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "planes_vuelo")
public class PlanVuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ubicacion;

    private Double latitud;

    private Double longitud;

    private Double altitudMaxima;

    private LocalDate fechaVuelo;

    private String estado;

    private Long pilotoId;

    private Long droneId;

    private Long empresaMandanteId;

    private Long empresaProveedoraId;

    public PlanVuelo() {
    }

    public Long getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public Double getLatitud() {
        return latitud;
    }

    public Double getLongitud() {
        return longitud;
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

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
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

