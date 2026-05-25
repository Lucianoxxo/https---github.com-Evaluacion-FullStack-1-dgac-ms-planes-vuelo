package com.example.dgac_ms_planes_vuelo.client;

import org.springframework.stereotype.Component;

@Component
public class PilotoClient {

    public String obtenerPilotoPorDefecto() {
        return "Piloto no disponible";
    }
}

