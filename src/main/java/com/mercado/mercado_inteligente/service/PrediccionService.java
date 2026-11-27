package com.mercado.mercado_inteligente.service;

import com.mercado.mercado_inteligente.model.Producto;
import com.mercado.mercado_inteligente.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrediccionService {

    private final ProductoRepository repository;

    public PrediccionService(ProductoRepository repository) {
        this.repository = repository;
    }

    // Devuelve los productos con mayor probabilidad de ser necesitados hoy
    public List<Producto> obtenerSugerenciasDeCompra() {
        List<Producto> todos = repository.findAll();
        LocalDate hoy = LocalDate.now();

        return todos.stream()
                .filter(p -> p.getStock() > 0) // Solo sugerir si hay disponibilidad
                .sorted(Comparator.comparingDouble((Producto p) -> calcularPuntajePrediccion(p, hoy)).reversed())
                .limit(3) // Top 3 productos predichos
                .collect(Collectors.toList());
    }

    private double calcularPuntajePrediccion(Producto p, LocalDate hoy) {
        if (p.getUltimaCompra() == null || p.getFrecuenciaDiasPromedio() <= 0) {
            return p.getVecesComprado() * 0.5;
        }
        
        long diasTranscurridos = ChronoUnit.DAYS.between(p.getUltimaCompra(), hoy);
        // Ratio: si es >= 1.0 significa que ya tocaba volver a comprarlo
        double ratioCiclo = (double) diasTranscurridos / p.getFrecuenciaDiasPromedio();
        
        return (ratioCiclo * 10) + (p.getVecesComprado() * 0.2);
    }

    // Actualiza los datos cuando el usuario realiza una compra real
    public void registrarCompra(Long productoId) {
        repository.findById(productoId).ifPresent(producto -> {
            LocalDate hoy = LocalDate.now();
            if (producto.getUltimaCompra() != null) {
                long diasDesdeUltima = ChronoUnit.DAYS.between(producto.getUltimaCompra(), hoy);
                if (diasDesdeUltima > 0) {
                    // Recalcula el promedio móvil de frecuencia de compra
                    int nuevoPromedio = (int) ((producto.getFrecuenciaDiasPromedio() + diasDesdeUltima) / 2);
                    producto.setFrecuenciaDiasPromedio(Math.max(1, nuevoPromedio));
                }
            }
            producto.setVecesComprado(producto.getVecesComprado() + 1);
            producto.setUltimaCompra(hoy);
            producto.setStock(Math.max(0, producto.getStock() - 1));
            repository.save(producto);
        });
    }
}