package com.maria.repository;

import com.maria.entity.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Esto es muy útil: permite buscar por sección (MUJER/HOMBRE) automáticamente
    List<Producto> findBySeccion(String seccion);
    
    // Y esto para buscar por categoría (PLATA, CERAMICA...)
    List<Producto> findByCategoria(String categoria);
}