package com.example.tienda_online.controller.web;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.*;
import com.example.tienda_online.service.AppUserService;
import com.example.tienda_online.service.OrderService;
import com.example.tienda_online.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class OrderController {

    private final OrderService orderService;
    private final ProductService productService;
    private final AppUserService appUserService;

    public OrderController(OrderService orderService,
                           ProductService productService,
                           AppUserService appUserService) {
        this.orderService = orderService;
        this.productService = productService;
        this.appUserService = appUserService;
    }

    // 1. Catálogo con campo de cantidad por producto
    @GetMapping("/nuevo")
    public String newOrderForm(Model model) {
        model.addAttribute("products", productService.findAll());
        return "pedidos/nuevo";
    }

    // 2. Crear el pedido del usuario autenticado
    @PostMapping("/guardar")
    public String createOrder(@RequestParam(required = false) List<Long> productIds,
                              @RequestParam(required = false) List<Integer> quantities,
                              Principal principal,
                              RedirectAttributes redirectAttributes) {
        AppUser user = appUserService.findByUsername(principal.getName());
        List<OrderItem> items = new ArrayList<>();

        if (productIds != null && quantities != null) {
            for (int i = 0; i < productIds.size(); i++) {
                Integer qty = quantities.get(i);
                if (qty != null && qty > 0) {
                    Product product = new Product();
                    product.setId(productIds.get(i));

                    OrderItem item = new OrderItem();
                    item.setProduct(product);
                    item.setQuantity(qty);
                    items.add(item);
                }
            }
        }

        try {
            Order pedidoCreado = orderService.crearPedido(user, items);
            redirectAttributes.addFlashAttribute("success", "Pedido #" + pedidoCreado.getId() + " creado correctamente");
            return "redirect:/pedidos/mis";
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "orders/new";
        }
    }

    // 3. Pedidos del usuario autenticado
    @GetMapping("/mis")
    public String myOrders(Principal principal, Model model) {
        AppUser user = appUserService.findByUsername(principal.getName());
        List<Order> orders = orderService.findByUserId(user.getId());
        model.addAttribute("orders", orders);
        model.addAttribute("orderService", orderService); // Útil para calcular totales en Thymeleaf
        return "orders/mine";
    }

    // 4. Detalle de un pedido (líneas y total)
    @GetMapping("/{id}")
    public String orderDetail(@PathVariable Long id,
                              Principal principal,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        Order order = orderService.findById(id);
        if (order == null) {
            redirectAttributes.addFlashAttribute("error", "El pedido no existe");
            return "orders/detail";
        }

        // Seguridad extra: si es CLIENTE, solo puede ver sus propios pedidos
        AppUser currentUser = appUserService.findByUsername(principal.getName());
        boolean isStaff = currentUser.getRoles().stream()
                .anyMatch(r -> r.getName().equals("ADMIN") || r.getName().equals("GESTOR"));

        if (!isStaff && !order.getUser().getId().equals(currentUser.getId())) {
            return "redirect:/acceso-denegado";
        }

        model.addAttribute("order", order);
        model.addAttribute("total", orderService.calcularTotal(order));
        model.addAttribute("statuses", OrderStatus.values());
        return "pedidos/detalle";
    }

    // 5. Todos los pedidos (para ADMIN / GESTOR)
    @GetMapping
    public String allOrders(Model model) {
        model.addAttribute("orders", orderService.findAll());
        model.addAttribute("orderService", orderService);
        model.addAttribute("statuses", OrderStatus.values());
        return "orders/list";
    }

    // 6. Cambiar el estado de un pedido (para ADMIN / GESTOR)
    @PostMapping("/{id}/estado")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam OrderStatus status,
                               RedirectAttributes redirectAttributes) {
        try {
            orderService.cambiarEstado(id, status);
            redirectAttributes.addFlashAttribute("success", "Estado del pedido actualizado a " + status);
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/pedidos";
    }

    // 7. Cancelar un pedido en estado PENDING (CLIENTE si es suyo, o GESTOR/ADMIN)
    @PostMapping("/{id}/cancelar")
    public String cancelOrder(@PathVariable Long id,
                              Principal principal,
                              RedirectAttributes redirectAttributes) {
        Order order = orderService.findById(id);
        if (order == null) {
            redirectAttributes.addFlashAttribute("error", "El pedido no existe");
            return "redirect:/";
        }

        AppUser currentUser = appUserService.findByUsername(principal.getName());
        boolean isStaff = currentUser.getRoles().stream()
                .anyMatch(r -> r.getName().equals("ADMIN") || r.getName().equals("GESTOR"));

        if (!isStaff && !order.getUser().getId().equals(currentUser.getId())) {
            return "redirect:/acceso-denegado";
        }

        try {
            orderService.cancelarPedido(id);
            redirectAttributes.addFlashAttribute("success", "Pedido #" + id + " cancelado y stock devuelto");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return isStaff ? "redirect:/pedidos" : "redirect:/pedidos/mis";
    }
}