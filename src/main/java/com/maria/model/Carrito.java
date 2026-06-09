package com.maria.model;

import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Component
@SessionScope(proxyMode = ScopedProxyMode.TARGET_CLASS)
public class Carrito implements Serializable {


    private static final long serialVersionUID = 1L;
    private List<ItemCarrito> items = new ArrayList<>();

    public List<ItemCarrito> getItems() {
        return items;
    }

    // CORREGIDO: Al añadir desde el inicio, si se repite el producto, no permite superar el stock máximo
    public void agregarProducto(ItemCarrito nuevoItem) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getId().equals(nuevoItem.getProducto().getId())) {
                int cantidadFinal = item.getCantidad() + nuevoItem.getCantidad();
                int stockMaximo = item.getProducto().getStock();
                
                // Si al volver a añadir el mismo producto superamos el stock, lo clavamos en el máximo
                if (cantidadFinal > stockMaximo) {
                    item.setCantidad(stockMaximo);
                } else {
                    item.setCantidad(cantidadFinal);
                }
                return;
            }
        }
        items.add(nuevoItem);
    }

    public void actualizarCantidad(Long id, int cantidad) {
        if (cantidad <= 0) {
            eliminar(id);
            return;
        }
        for (ItemCarrito item : items) {
            if (item.getProducto().getId().equals(id)) {
                item.setCantidad(cantidad);
                break;
            }
        }
    }

    public void eliminar(Long id) {
        items.removeIf(item -> item.getProducto().getId().equals(id));
    }

    public void vaciar() {
        items.clear();
    }

    public double getTotal() {
        return items.stream()
                    .mapToDouble(i -> i.getProducto().getPrecio() * i.getCantidad())
                    .sum();
    }

    public int getCantidadTotal() {
        return items.stream().mapToInt(ItemCarrito::getCantidad).sum();
    }
}