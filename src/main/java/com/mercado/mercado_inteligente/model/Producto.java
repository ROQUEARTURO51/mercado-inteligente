package com.mercado.mercado_inteligente.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    
    // Campos para el algoritmo de predicción
    private int vecesComprado;
    private int frecuenciaDiasPromedio; // Cada cuántos días se suele comprar
    private LocalDate ultimaCompra;

    public Producto() {}

    public Producto(String nombre, String categoria, double precio, int stock, int vecesComprado, int frecuenciaDiasPromedio, LocalDate ultimaCompra) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.vecesComprado = vecesComprado;
        this.frecuenciaDiasPromedio = frecuenciaDiasPromedio;
        this.ultimaCompra = ultimaCompra;
    }

    // Getters y Setters (En VS Code puedes generarlos con clic derecho -> Source Action -> Generate Getters and Setters)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getVecesComprado() { return vecesComprado; }
    public void setVecesComprado(int vecesComprado) { this.vecesComprado = vecesComprado; }
    public int getFrecuenciaDiasPromedio() { return frecuenciaDiasPromedio; }
    public void setFrecuenciaDiasPromedio(int frecuenciaDiasPromedio) { this.frecuenciaDiasPromedio = frecuenciaDiasPromedio; }
    public LocalDate getUltimaCompra() { return ultimaCompra; }
    public void setUltimaCompra(LocalDate ultimaCompra) { this.ultimaCompra = ultimaCompra; }
}