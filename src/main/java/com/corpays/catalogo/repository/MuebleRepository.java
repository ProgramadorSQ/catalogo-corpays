package com.corpays.catalogo.repository;

import com.corpays.catalogo.model.Mueble;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MuebleRepository {

    private final List<Mueble> catalogo = List.of(
            new Mueble(
                    1L,
                    "Tocador Hollywood 110 cm",
                    "Tocadores",
                    "110 x 45 x 150 cm",
                    18,
                    680.00,
                    true,
                    List.of("Blanco", "Roble", "Caramelo"),
                    "https://images.unsplash.com/photo-1595428774223-ef52624120d2?auto=format&fit=crop&w=800&q=80",
                    "Tocador en melamina de 18 mm con espejo, cajones con correderas suaves e iluminacion LED."
            ),
            new Mueble(
                    2L,
                    "Ropero Moderno con Espejo",
                    "Roperos",
                    "160 x 55 x 210 cm",
                    18,
                    1290.00,
                    true,
                    List.of("Blanco", "Humo", "Roble"),
                    "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?auto=format&fit=crop&w=800&q=80",
                    "Amplio ropero con puertas abatibles, espejo de cuerpo entero y distribucion interna optimizada."
            ),
            new Mueble(
                    3L,
                    "Zapatera Organizadora Compacta",
                    "Zapateras",
                    "80 x 35 x 105 cm",
                    18,
                    340.00,
                    false,
                    List.of("Blanco", "Caramelo", "Gris"),
                    "https://images.unsplash.com/photo-1538688525198-9b88f6f53126?auto=format&fit=crop&w=800&q=80",
                    "Zapatera en melamina de 18 mm ideal para entradas y dormitorios, con compartimentos ventilados."
            ),
            new Mueble(
                    4L,
                    "Centro de Entretenimiento TV",
                    "Centros TV",
                    "180 x 40 x 55 cm",
                    18,
                    590.00,
                    true,
                    List.of("Roble", "Negro", "Blanco"),
                    "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=800&q=80",
                    "Mueble bajo para TV de hasta 65 pulgadas con pasacables y repisas flotantes."
            )
    );

    public List<Mueble> findAll() {
        return catalogo;
    }

    public Optional<Mueble> findById(Long id) {
        return catalogo.stream().filter(m -> m.id().equals(id)).findFirst();
    }
}
