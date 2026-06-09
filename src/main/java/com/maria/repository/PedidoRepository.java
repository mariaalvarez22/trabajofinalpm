package com.maria.repository;

import com.maria.entity.Pedido;
import com.maria.entity.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    // Este método es genial: te permite buscar todos los pedidos de un usuario específico
    List<Pedido> findByUsuario(Usuario usuario);
    
    // Este te permite buscar pedidos por estado (muy útil para el Admin)
    List<Pedido> findByEstado(com.maria.entity.EstadoPedido estado);
    }