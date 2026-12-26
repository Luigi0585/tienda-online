package com.example.tienda_online.controller.web;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.AppUser;
import com.example.tienda_online.service.AppUserService;
import com.example.tienda_online.service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/admin/usuarios")
public class UserAdminController {

    private final AppUserService appUserService;
    private final RoleService roleService;

    public UserAdminController(AppUserService appUserService, RoleService roleService) {
        this.appUserService = appUserService;
        this.roleService = roleService;
    }

    // 1. Lista de usuarios con sus roles
    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", appUserService.findAll());
        return "admin/usuarios/list";
    }

    // 2. Formulario para cambiar los roles de un usuario
    @GetMapping("/editar/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        AppUser user = appUserService.findById(id);
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "El usuario no existe");
            return "redirect:/admin/usuarios";
        }
        model.addAttribute("user", user);
        model.addAttribute("allRoles", roleService.findAll());
        return "admin/usuarios/form";
    }

    // 3. Guardar los roles seleccionados
    @PostMapping("/guardar")
    public String saveRoles(@RequestParam Long id,
                            @RequestParam(required = false) List<Long> roleIds,
                            RedirectAttributes redirectAttributes) {
        try {
            appUserService.cambiarRoles(id, roleIds);
            redirectAttributes.addFlashAttribute("success", "Roles actualizados correctamente");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/usuarios";
    }

    // 4. Activar o desactivar cuenta (impidiendo que un admin se desactive a sí mismo)
    @PostMapping("/{id}/activar")
    public String toggleActive(@PathVariable Long id,
                               Principal principal,
                               RedirectAttributes redirectAttributes) {
        AppUser targetUser = appUserService.findById(id);
        if (targetUser == null) {
            redirectAttributes.addFlashAttribute("error", "El usuario no existe");
            return "redirect:/admin/usuarios";
        }

        if (targetUser.getUsername().equals(principal.getName())) {
            redirectAttributes.addFlashAttribute("error", "No puedes desactivar tu propia cuenta de administrador");
            return "redirect:/admin/usuarios";
        }

        try {
            appUserService.toggleActivo(id);
            redirectAttributes.addFlashAttribute("success", "Estado del usuario actualizado");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/usuarios";
    }
}