package com.maria.controller;

import com.maria.entity.Favorito;
import com.maria.entity.Producto;
import com.maria.entity.Usuario;
import com.maria.repository.FavoritoRepository;
import com.maria.service.ProductoService;
import com.maria.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/favoritos")
public class FavoritosController {

    private final FavoritoRepository favoritoRepository;
    private final ProductoService productoService;
    private final UsuarioRepository usuarioRepository; 

    public FavoritosController(FavoritoRepository favoritoRepository, ProductoService productoService, UsuarioRepository usuarioRepository) {
        this.favoritoRepository = favoritoRepository;
        this.productoService = productoService;
        this.usuarioRepository = usuarioRepository;
    }

    // 1. Ver la pantalla de favoritos del usuario autenticado
    @GetMapping
    public String verFavoritos(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login"; 
        }
        
        // CORRECCIÓN: Se cambia findByUsername por findByEmail
        Usuario usuario = usuarioRepository.findByEmail(principal.getName()).orElse(null);
        
        if (usuario != null) {
            List<Favorito> listaFavs = favoritoRepository.findByUsuario(usuario);
            model.addAttribute("favoritos", listaFavs);
        }
        
        return "favoritos";
    }

    // 2. Método para alternar la estrella (Añadir/Eliminar de la BD)
    @PostMapping("/alternar")
    public String alternarFavorito(@RequestParam("id") Long productoId, Principal principal, @RequestHeader(value = "referer", required = false) String referer) {
        if (principal == null) {
            return "redirect:/login";
        }

        // CORRECCIÓN: Se cambia findByUsername por findByEmail
        Usuario usuario = usuarioRepository.findByEmail(principal.getName()).orElse(null);
        
        if (usuario != null) {
            Optional<Favorito> existente = favoritoRepository.findByUsuarioAndProductoId(usuario, productoId);

            if (existente.isPresent()) {
                favoritoRepository.delete(existente.get());
            } else {
                Producto producto = productoService.obtener(productoId);
                if (producto != null) {
                    favoritoRepository.save(new Favorito(usuario, producto));
                }
            }
        }

        return (referer != null) ? "redirect:" + referer : "redirect:/";
    }
}