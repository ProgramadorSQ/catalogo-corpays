package com.corpays.catalogo.service;

import com.corpays.catalogo.model.Mueble;
import com.corpays.catalogo.repository.MuebleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MuebleService {

    private final MuebleRepository repository;

    public MuebleService(MuebleRepository repository) {
        this.repository = repository;
    }

    public List<Mueble> listarMuebles(String categoria, String busqueda) {
        return repository.findAll().stream()
                .filter(m -> categoria == null || categoria.isBlank() || categoria.equalsIgnoreCase("Todos")
                        || m.categoria().equalsIgnoreCase(categoria))
                .filter(m -> busqueda == null || busqueda.isBlank()
                        || m.nombre().toLowerCase().contains(busqueda.toLowerCase())
                        || m.descripcion().toLowerCase().contains(busqueda.toLowerCase()))
                .toList();
    }

    public List<String> listarCategorias() {
        return repository.findAll().stream()
                .map(Mueble::categoria)
                .distinct()
                .toList();
    }

    public Optional<Mueble> obtenerPorId(Long id) {
        return repository.findById(id);
    }
}
