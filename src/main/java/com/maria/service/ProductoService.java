package com.maria.service;

import com.maria.entity.Producto;
import com.maria.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Comparator; // Necesario para ordenar
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarFiltrado(String q, String categoria, String seccion, String sort) {
        return productoRepository.findAll().stream()
            // Filtros
            .filter(p -> q == null || q.isEmpty() || p.getNombre().toLowerCase().contains(q.toLowerCase()))
            .filter(p -> categoria == null || categoria.isEmpty() || p.getCategoria().equalsIgnoreCase(categoria))
            .filter(p -> seccion == null || seccion.isEmpty() || p.getSeccion().equalsIgnoreCase(seccion))
            // Lógica de Ordenación (Añadida)
            .sorted((p1, p2) -> {
                if ("categoria_desc".equals(sort)) {
                    return p2.getNombre().compareToIgnoreCase(p1.getNombre());
                } else {
                    return p1.getNombre().compareToIgnoreCase(p2.getNombre());
                }
            })
            .collect(Collectors.toList());
    }

    public Producto obtener(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    // Añadido para que PedidoService y ProductoController puedan guardar cambios de stock o nuevos productos
    public void guardar(Producto p) {
        productoRepository.save(p);
    }

    public void descontarStock(Long id, int cantidad) {
        Producto p = obtener(id);
        if (p != null && p.getStock() >= cantidad) {
            p.setStock(p.getStock() - cantidad);
            productoRepository.save(p);
        } else {
            throw new RuntimeException("No hay stock suficiente");
        }
    }

    // NUEVO: Método añadido para que el Administrador pueda eliminar artículos de la tienda
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}