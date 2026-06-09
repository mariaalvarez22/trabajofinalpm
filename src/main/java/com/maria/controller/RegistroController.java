package com.maria.controller;

import com.maria.entity.Usuario;
import com.maria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        // Marcamos campos obligatorios básicos por si acaso
        if (usuario.getNombre() == null || usuario.getEmail() == null || usuario.getPassword() == null) {
            return "redirect:/registro?error";
        }
        
        usuario.setRol("USER");
        usuarioRepository.save(usuario);
        return "redirect:/login?exito";
    }
}