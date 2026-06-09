package com.maria.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Component
@SessionScope
public class Favoritos implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<ItemFavorito> items = new ArrayList<>();

    public List<ItemFavorito> getItems() { return items; }

    public void agregar(ItemFavorito nuevoItem) {
        // Si ya existe, no lo duplicamos
        for (ItemFavorito item : items) {
            if (item.getProducto().getId().equals(nuevoItem.getProducto().getId())) {
                return;
            }
        }
        items.add(nuevoItem);
    }

    public void eliminar(Long id) {
        items.removeIf(item -> item.getProducto().getId().equals(id));
    }

    public boolean contiene(Long id) {
        return items.stream().anyMatch(item -> item.getProducto().getId().equals(id));
    }

    public int getCantidadTotal() {
        return items.size();
    }
}
