package com.maria.service;

import com.maria.dto.DatosEnvio;
import com.maria.entity.*;
import com.maria.model.*; // Donde tienes tu clase Carrito y ItemCarrito
import com.maria.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PedidoService {
    
    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private ProductoService productoService;

    @Transactional
    public void confirmarPedido(Carrito carrito, Usuario usuario, DatosEnvio datosEnvio) {

        if (carrito.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        // 1. Creamos el objeto Pedido y llenamos sus datos
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario); // Asociamos el usuario
        pedido.setTotal(carrito.getTotal());
        pedido.setNombreEnvio(datosEnvio.getNombreEnvio());
        pedido.setDireccionEnvio(datosEnvio.getDireccionEnvio());
        pedido.setTelefonoEnvio(datosEnvio.getTelefonoEnvio());
        pedido.setEstado(EstadoPedido.PENDIENTE); // Estado inicial

        // 2. Procesamos cada producto del carrito
        for (ItemCarrito item : carrito.getItems()) {
            Producto p = item.getProducto();
            
            // Validar stock
            if (p.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + p.getNombre());
            }
            
            // Descontar stock
            p.setStock(p.getStock() - item.getCantidad());
            productoService.guardar(p); 

            // Crear la línea de pedido
            LineaPedido linea = new LineaPedido();
            linea.setProducto(p);
            linea.setCantidad(item.getCantidad());
            linea.setPrecioUnitario(p.getPrecio());
            
            // Añadir al pedido (esto usa el método que ya tienes en tu clase Pedido)
            pedido.addLinea(linea);
        }
        
        // 3. Guardar el pedido (esto guarda el pedido y sus líneas automáticamente)
        pedidoRepository.save(pedido);
    }

    public List<Pedido> obtenerTodos() {
        return pedidoRepository.findAll();
    }
 //admin

    public List<Pedido> obtenerTodosLosPedidos() {
        return pedidoRepository.findAll();
    }

    public void actualizarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        pedido.setEstado(nuevoEstado);
        pedidoRepository.save(pedido);
    }
}