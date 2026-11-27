package com.mercado.mercado_inteligente;

import com.mercado.mercado_inteligente.model.Producto;
import com.mercado.mercado_inteligente.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosIniciales(ProductoRepository repository) {
        return args -> {
            LocalDate hoy = LocalDate.now();
            // Leche: se compra cada 5 días, última vez hace 6 días -> ALTA PREDICCIÓN
            repository.save(new Producto("Leche Entera 1L", "Lácteos", 4.50, 20, 15, 5, hoy.minusDays(6)));
            // Pan: se compra cada 3 días, última vez hace 4 días -> ALTA PREDICCIÓN
            repository.save(new Producto("Pan Integral", "Panadería", 6.00, 15, 22, 3, hoy.minusDays(4)));
            // Arroz: se compra cada 30 días, última vez hace 5 días -> BAJA PREDICCIÓN
            repository.save(new Producto("Arroz Extra 5kg", "Abarrotes", 22.00, 10, 8, 30, hoy.minusDays(5)));
            // Café: se compra cada 15 días, última vez hace 15 días -> ALTA PREDICCIÓN
            repository.save(new Producto("Café Pasado 250g", "Desayuno", 18.50, 12, 10, 15, hoy.minusDays(15)));
            // Aceite: se compra cada 20 días, última vez hace 2 días -> BAJA PREDICCIÓN
            repository.save(new Producto("Aceite Vegetal 1L", "Abarrotes", 9.80, 18, 6, 20, hoy.minusDays(2)));
        };
    }
}