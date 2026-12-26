package com.example.tienda_online.controller.web;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.Tag;
import com.example.tienda_online.service.TagService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tags", tagService.findAll());
        return "tags/list";
    }

    @GetMapping("/nuevo")
    public String createForm(Model model) {
        model.addAttribute("tag", new Tag());
        return "tags/form";
    }

    @PostMapping("/guardar")
    public String save(@Valid @ModelAttribute("tag") Tag tag,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "tags/form";
        }
        tagService.save(tag);
        redirectAttributes.addFlashAttribute("success", "Etiqueta guardada correctamente");
        return "redirect:/tags";
    }

    @GetMapping("/editar/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Tag tag = tagService.findById(id);
        if (tag == null) {
            redirectAttributes.addFlashAttribute("error", "La etiqueta no existe");
            return "redirect:/tags";
        }
        model.addAttribute("tag", tag);
        return "tags/form";
    }

    @PostMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            tagService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Etiqueta eliminada correctamente");
        } catch (BusinessException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/tags";
    }
}