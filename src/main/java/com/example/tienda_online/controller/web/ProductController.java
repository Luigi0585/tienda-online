package com.example.tienda_online.controller.web;

import com.example.tienda_online.model.Product;
import com.example.tienda_online.service.BrandService;
import com.example.tienda_online.service.CategoryService;
import com.example.tienda_online.service.ProductService;
import com.example.tienda_online.service.TagService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final BrandService brandService;
    private final TagService tagService;

    public ProductController(ProductService productService,
                             CategoryService categoryService,
                             BrandService brandService,
                             TagService tagService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.brandService = brandService;
        this.tagService = tagService;
    }

    // Método auxiliar para cargar selects y checkboxes del formulario
    private void cargarDatosFormulario(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("brands", brandService.findAll());
        model.addAttribute("tags", tagService.findAll());
    }

    // 1. Listar productos con filtros opcionales ?categoryId= y ?q=
    @GetMapping
    public String list(@RequestParam(required = false) Long categoryId,
                       @RequestParam(required = false) String q,
                       Model model) {
        model.addAttribute("products", productService.filtrar(categoryId, null, q));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("q", q);
        return "products/list";
    }

    // 2. Formulario nuevo producto
    @GetMapping("/nuevo")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        cargarDatosFormulario(model);
        return "products/form";
    }

    // 3. Guardar producto (crear o actualizar) con validación
    @PostMapping("/guardar")
    public String save(@Valid @ModelAttribute("product") Product product,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        // Comprobamos manualmente que haya elegido categoría y marca (al tener FetchType.LAZY)
        if (product.getCategory() == null || product.getCategory().getId() == null) {
            result.rejectValue("category", "error.product", "Debes seleccionar una categoría");
        }
        if (product.getBrand() == null || product.getBrand().getId() == null) {
            result.rejectValue("brand", "error.product", "Debes seleccionar una marca");
        }

        if (result.hasErrors()) {
            cargarDatosFormulario(model);
            return "products/form";
        }

        productService.save(product);
        redirectAttributes.addFlashAttribute("success", "Producto guardado correctamente");
        return "redirect:/products";
    }

    // 4. Formulario editar producto existente
    @GetMapping("/editar/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Product product = productService.findById(id);
        if (product == null) {
            redirectAttributes.addFlashAttribute("error", "El producto no existe");
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        cargarDatosFormulario(model);
        return "products/form";
    }

    // 5. Eliminar producto
    @PostMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        productService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Producto eliminado correctamente");
        return "redirect:/products";
    }
}