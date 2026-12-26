package com.example.tienda_online.controller.web;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.Category;
import com.example.tienda_online.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // 1. Listar categorías
    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "categories/list";
    }

    // 2. Formulario nueva categoría
    @GetMapping("/nuevo")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/form";
    }

    // 3. Guardar (crear o actualizar) con validación
    @PostMapping("/guardar")
    public String save(@Valid @ModelAttribute("category") Category category,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "categories/form";
        }
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("success", "Categoría guardada correctamente");
        return "redirect:/categories";
    }

    // 4. Formulario editar categoría existente
    @GetMapping("/editar/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Category category = categoryService.findById(id);
        if (category == null) {
            redirectAttributes.addFlashAttribute("error", "La categoría no existe");
            return "redirect:/categories";
        }
        model.addAttribute("category", category);
        return "categories/form";
    }

    // 5. Eliminar categoría (capturando la regla de negocio)
    @PostMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Categoría eliminada correctamente");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/categories";
    }
}