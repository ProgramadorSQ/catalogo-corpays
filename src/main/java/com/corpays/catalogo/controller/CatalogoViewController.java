package com.corpays.catalogo.controller;

import com.corpays.catalogo.service.MuebleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CatalogoViewController {

    private final MuebleService muebleService;

    public CatalogoViewController(MuebleService muebleService) {
        this.muebleService = muebleService;
    }

    @GetMapping("/")
    public String inicio(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String q,
            Model model
    ) {
        model.addAttribute("marca", "CORPAYS");
        model.addAttribute("categorias", muebleService.listarCategorias());
        model.addAttribute("categoriaSeleccionada", categoria != null ? categoria : "Todos");
        model.addAttribute("busqueda", q != null ? q : "");
        model.addAttribute("muebles", muebleService.listarMuebles(categoria, q));
        return "index";
    }
}
