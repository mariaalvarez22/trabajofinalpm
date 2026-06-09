package com.maria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; // Añadido PostMapping
import org.springframework.beans.factory.ObjectProvider;
import java.util.List;
import java.util.ArrayList;
import java.security.Principal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

import com.maria.entity.*;
import com.maria.service.*; // Inyectaremos PedidoService
import com.maria.model.Carrito;
import com.maria.repository.FavoritoRepository;
import com.maria.repository.UsuarioRepository;

@Controller
public class HomeController {

    private final ProductoService productoService;
    private final PedidoService pedidoService; // Usamos el Service, no el Repository
    private final ObjectProvider<Carrito> carritoProvider;
    private final FavoritoRepository favoritoRepository;
    private final UsuarioRepository usuarioRepository;

    // Constructor actualizado
    public HomeController(ProductoService productoService, 
                          PedidoService pedidoService,
                          ObjectProvider<Carrito> carritoProvider, 
                          FavoritoRepository favoritoRepository, 
                          UsuarioRepository usuarioRepository) {
        this.productoService = productoService;
        this.pedidoService = pedidoService;
        this.carritoProvider = carritoProvider;
        this.favoritoRepository = favoritoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/")
    public String index(
            @RequestParam(name = "q", required = false) String q,
            @RequestParam(name = "categoria", required = false) String categoria,
            @RequestParam(name = "seccion", required = false) String seccion,
            @RequestParam(name = "sort", defaultValue = "categoria_asc") String sort, 
            Model model) { 
            
        Carrito carrito = carritoProvider.getIfAvailable();
        model.addAttribute("cantidadCarrito", (carrito != null) ? carrito.getCantidadTotal() : 0);
            
        String queryLimpia = (q == null || q.trim().equalsIgnoreCase("null")) ? "" : q.trim();
        List<Producto> listaProductos = productoService.listarFiltrado(queryLimpia, categoria, seccion, sort);
        model.addAttribute("productos", listaProductos);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
            Usuario usuario = usuarioRepository.findByEmail(auth.getName()).orElse(null);
            if (usuario != null) {
                model.addAttribute("favIds", favoritoRepository.findByUsuario(usuario).stream().map(f -> f.getProducto().getId()).toList());
                model.addAttribute("totalFavs", favoritoRepository.countByUsuario(usuario));
                
                if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                    model.addAttribute("pedidos", pedidoService.obtenerTodosLosPedidos());
                }
            }
        }
        return "Index"; 
    }

    // MÉTODO PARA ACTUALIZAR ESTADO (Añadido)
    @PostMapping("/admin/pedido/actualizar")
    public String actualizarEstado(@RequestParam Long id, @RequestParam EstadoPedido nuevoEstado) {
        pedidoService.actualizarEstado(id, nuevoEstado);
        return "redirect:/"; 
    }
}