package com.maria.controller;

import com.maria.entity.EstadoPedido;
import com.maria.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private PedidoService pedidoService;

    // Ya no necesitas este método si gestionas todo desde el index.html
    // Pero si quieres mantenerlo, no afecta al funcionamiento del modal.
    @GetMapping("/pedidos")
    public String listarPedidos() {
        return "redirect:/";
    }

    @PostMapping("/pedidos/cambiar-estado")
    public String cambiarEstado(@RequestParam Long id, @RequestParam EstadoPedido estado) {
        // Ejecuta el cambio en la base de datos
        pedidoService.actualizarEstado(id, estado);
        
        // MODIFICACIÓN: Redirigimos a "/" para que la página principal se recargue 
        // y el admin vea el cambio reflejado inmediatamente en el modal.
        return "redirect:/"; 
    }
}