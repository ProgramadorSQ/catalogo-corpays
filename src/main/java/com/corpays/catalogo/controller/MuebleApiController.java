package com.corpays.catalogo.controller;

import com.corpays.catalogo.model.Mueble;
import com.corpays.catalogo.service.MuebleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/muebles")
public class MuebleApiController {

    private final MuebleService muebleService;

    public MuebleApiController(MuebleService muebleService) {
        this.muebleService = muebleService;
    }

    @GetMapping
    public List<Mueble> listar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String q
    ) {
        return muebleService.listarMuebles(categoria, q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mueble> detalle(@PathVariable Long id) {
        return muebleService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
