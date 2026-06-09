package com.maria.repository;

import com.maria.entity.Favorito;
import com.maria.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FavoritoRepository extends JpaRepository<Favorito, Long> {
    
    // Devuelve la lista de favoritos de un usuario concreto
    List<Favorito> findByUsuario(Usuario usuario);
    
    // Busca si ya existe un favorito concreto para no duplicarlo
    Optional<Favorito> findByUsuarioAndProductoId(Usuario usuario, Long productoId);
    
    // Cuenta cuántos favoritos tiene un usuario (para el contador del header)
    long countByUsuario(Usuario usuario);
}