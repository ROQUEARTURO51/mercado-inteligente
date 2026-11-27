package com.mercado.mercado_inteligente.controller;

import com.mercado.mercado_inteligente.repository.ProductoRepository;
import com.mercado.mercado_inteligente.service.PrediccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MercadoController {

    private final ProductoRepository productoRepository;
    private final PrediccionService prediccionService;

    public MercadoController(ProductoRepository productoRepository, PrediccionService prediccionService) {
        this.productoRepository = productoRepository;
        this.prediccionService = prediccionService;
    }

    @GetMapping("/")
    public String verMercado(Model model) {
        model.addAttribute("sugerencias", prediccionService.obtenerSugerenciasDeCompra());
        model.addAttribute("productos", productoRepository.findAll());
        return "index";
    }

    @PostMapping("/comprar/{id}")
    public String comprarProducto(@PathVariable Long id) {
        prediccionService.registrarCompra(id);
        return "redirect:/";
    }
}