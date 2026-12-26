package com.example.tienda_online.controller.web;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.Brand;
import com.example.tienda_online.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("brands", brandService.findAll());
        return "brands/list";
    }

    @GetMapping("/nuevo")
    public String createForm(Model model) {
        model.addAttribute("brand", new Brand());
        return "brands/form";
    }

    @PostMapping("/guardar")
    public String save(@Valid @ModelAttribute("brand") Brand brand,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "brands/form";
        }
        brandService.save(brand);
        redirectAttributes.addFlashAttribute("success", "Marca guardada correctamente");
        return "redirect:/brands";
    }

    @GetMapping("/editar/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Brand brand = brandService.findById(id);
        if (brand == null) {
            redirectAttributes.addFlashAttribute("error", "La marca no existe");
            return "redirect:/brands";
        }
        model.addAttribute("brand", brand);
        return "brands/form";
    }

    @PostMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            brandService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Marca eliminada correctamente");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/brands";
    }
}