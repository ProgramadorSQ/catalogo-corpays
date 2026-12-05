package com.corpays.catalogo.model;

import java.util.List;

public record Mueble(
        Long id,
        String nombre,
        String categoria,
        String dimensionesCm,
        int espesorMm,
        double precioSoles,
        boolean incluyeLed,
        List<String> coloresDisponibles,
        String imagenUrl,
        String descripcion
) {
}
