package com.maria.controller;

import com.maria.entity.Producto;
import com.maria.service.ProductoService;
import com.maria.model.Favoritos;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;

@Controller
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;
    private final Favoritos favoritos;

    public ProductoController(ProductoService productoService, Favoritos favoritos) {
        this.productoService = productoService;
        this.favoritos = favoritos;
    }

    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtener(id);
        if (producto == null) {
            return "redirect:/";
        }
        model.addAttribute("producto", producto);
        return "Detalle";
    }

    @GetMapping("/admin/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "FormularioProducto";
    }

    @GetMapping("/admin/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtener(id);
        if (producto == null) {
            return "redirect:/";
        }
        model.addAttribute("producto", producto);
        return "FormularioProducto";
    }

    @PostMapping("/admin/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto, 
                                  @RequestParam("file") MultipartFile file) {
        try {
            // 1. Si hay archivo, lo guardamos
            if (!file.isEmpty()) {
                String rutaDestino = "C:/Users/HP/Desktop/cacharela_fotos/";
                String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                
                File directorio = new File(rutaDestino);
                if (!directorio.exists()) directorio.mkdirs();
                
                file.transferTo(new File(rutaDestino + nombreArchivo));
                producto.setImagenUrl(nombreArchivo);
            } 
            // 2. Si no hay archivo pero estamos editando (ID existe), recuperamos la anterior
            else if (producto.getId() != null) {
                Producto productoExistente = productoService.obtener(producto.getId());
                if (productoExistente != null) {
                    producto.setImagenUrl(productoExistente.getImagenUrl());
                }
            } 
            // 3. SI ES NUEVO Y NO HAY FOTO, debemos asignar al menos un valor por defecto
            else {
                producto.setImagenUrl("sin-imagen.jpg"); // O el nombre de una imagen por defecto
            }
            
            productoService.guardar(producto); 
            
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/producto/admin/nuevo?error=true";
        }
        
        return "redirect:/";
    }

    @GetMapping("/admin/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/";
    }
}