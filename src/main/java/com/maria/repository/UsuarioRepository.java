package com.maria.repository;

import com.maria.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Cambia 'findByUsername' por 'findByEmail'
    Optional<Usuario> findByEmail(String email);
}