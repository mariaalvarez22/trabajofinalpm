package com.maria.controller;

import com.maria.dto.DatosEnvio;
import com.maria.entity.Usuario;
import com.maria.model.Carrito;
import com.maria.repository.UsuarioRepository;
import com.maria.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.security.Principal;

@Controller
public class PedidoController {

    @Autowired private PedidoService pedidoService;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private Carrito carrito; 

    // --- NUEVO: Muestra el formulario de envío (checkout.html) ---
    @GetMapping("/checkout")
    public String mostrarCheckout() {
        return "checkout"; 
    }

    // --- Muestra la página de éxito ---
    @GetMapping("/confirmar")
    public String confirmar() {
        return "pedidoConfirmado";
    }

    // --- Procesa los datos del formulario y guarda el pedido ---
    @PostMapping("/carrito/procesar-pedido")
    public String procesarPedido(@ModelAttribute DatosEnvio datosEnvio, Principal principal) {
        
        Usuario usuario = usuarioRepository.findByEmail(principal.getName())
                          .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        pedidoService.confirmarPedido(carrito, usuario, datosEnvio);
        
        carrito.getItems().clear();
        
        return "redirect:/confirmar";
    }
}