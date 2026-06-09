package com.maria.controller;

import com.maria.model.Carrito;
import com.maria.model.ItemCarrito;
import com.maria.entity.Producto;
import com.maria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final Carrito carrito;
    private final ProductoService productoService;

    // Inyección de dependencias
    public CarritoController(Carrito carrito, ProductoService productoService) {
        this.carrito = carrito;
        this.productoService = productoService;
    }

    @ModelAttribute("carritoGlobal")
    public Carrito agregarCarritoGlobal() {
        return carrito;
    }

    @GetMapping
    public String verCarrito(Model model) {
        model.addAttribute("items", carrito.getItems());
        model.addAttribute("total", carrito.getTotal());
        return "carrito";
    }

    @PostMapping("/agregar")
    public String agregar(@RequestParam Long id, 
                          @RequestParam(defaultValue = "1") int cantidad, 
                          Principal principal, 
                          RedirectAttributes flash,
                          @RequestHeader(value = "referer", required = false) String referer) {
        
        // LOG PARA DEBUG: Si no ves esto en la consola, la petición no llega al servidor
        System.out.println("DEBUG: Intento de agregar producto ID: " + id + " con cantidad: " + cantidad);
        
        if (principal == null) {
            flash.addFlashAttribute("error", "Debes iniciar sesión para engadir artigos á bolsa.");
            return "redirect:/login"; 
        }
        
        Producto producto = productoService.obtener(id);
        if (producto != null) {
            int cantidadEnCarrito = carrito.getItems().stream()
                    .filter(i -> i.getProducto().getId().equals(id))
                    .mapToInt(ItemCarrito::getCantidad)
                    .sum();
            
            if ((cantidadEnCarrito + cantidad) > producto.getStock()) {
                flash.addFlashAttribute("error", "Non hai máis stock dispoñible.");
            } else {
                carrito.agregarProducto(new ItemCarrito(producto, cantidad));
                flash.addFlashAttribute("success", "Produto engadido correctamente.");
            }
        }
        
        return (referer != null) ? "redirect:" + referer : "redirect:/";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam Long id, @RequestParam int cantidad, RedirectAttributes flash) {
        carrito.actualizarCantidad(id, cantidad);
        flash.addFlashAttribute("success", "Bolsa actualizada.");
        return "redirect:/carrito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        carrito.eliminar(id);
        return "redirect:/carrito";
    }

    @PostMapping("/confirmar")
    public String confirmarCompra(RedirectAttributes flash) {
        try {
            for (ItemCarrito item : carrito.getItems()) {
                productoService.descontarStock(item.getProducto().getId(), item.getCantidad());
            }
            carrito.vaciar(); 
            return "redirect:/carrito/pedido-realizado";
        } catch (RuntimeException e) {
            flash.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/carrito";
        }
    }

    @GetMapping("/pedido-realizado")
    public String pedidoRealizado() {
        return "pedido_confirmado";
    }
}