package com.example.tienda_online.config;

import com.example.tienda_online.model.*;
import com.example.tienda_online.repository.*;
import com.example.tienda_online.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.data.jpa.repository.EntityGraph;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AppUserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final TagRepository tagRepository;
    private final ProductRepository productRepository;
    private final OrderService orderService;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           AppUserRepository userRepository,
                           CategoryRepository categoryRepository,
                           BrandRepository brandRepository,
                           TagRepository tagRepository,
                           ProductRepository productRepository,
                           OrderService orderService,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.brandRepository = brandRepository;
        this.tagRepository = tagRepository;
        this.productRepository = productRepository;
        this.orderService = orderService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Si ya hay roles, asumimos que los datos iniciales ya existen
        if (roleRepository.count() > 0) {
            return;
        }

        // 1. Roles (3)
        Role adminRole = roleRepository.save(Role.builder().name("ADMIN").build());
        Role gestorRole = roleRepository.save(Role.builder().name("GESTOR").build());
        Role clienteRole = roleRepository.save(Role.builder().name("CLIENTE").build());

        // 2. Usuarios (3) - Contraseña para todos: "1234"
        AppUser admin = userRepository.save(AppUser.builder()
                .username("admin")
                .email("admin@tienda.com")
                .password(passwordEncoder.encode("1234"))
                .enabled(true)
                .roles(Set.of(adminRole))
                .build());

        AppUser gestor = userRepository.save(AppUser.builder()
                .username("gestor")
                .email("gestor@tienda.com")
                .password(passwordEncoder.encode("1234"))
                .enabled(true)
                .roles(Set.of(gestorRole))
                .build());

        AppUser cliente = userRepository.save(AppUser.builder()
                .username("cliente")
                .email("cliente@tienda.com")
                .password(passwordEncoder.encode("1234"))
                .enabled(true)
                .roles(Set.of(clienteRole))
                .build());

        // 3. Categorías (4)
        Category catPortatiles = categoryRepository.save(Category.builder().name("Portátiles").description("Ordenadores portátiles y ultrabooks").build());
        Category catMoviles = categoryRepository.save(Category.builder().name("Smartphones").description("Teléfonos móviles de última generación").build());
        Category catAudio = categoryRepository.save(Category.builder().name("Audio").description("Auriculares y altavoces").build());
        Category catPerifericos = categoryRepository.save(Category.builder().name("Periféricos").description("Teclados, ratones y monitores").build());

        // 4. Marcas (4)
        Brand brandApple = brandRepository.save(Brand.builder().name("Apple").country("Estados Unidos").build());
        Brand brandSamsung = brandRepository.save(Brand.builder().name("Samsung").country("Corea del Sur").build());
        Brand brandLogitech = brandRepository.save(Brand.builder().name("Logitech").country("Suiza").build());
        Brand brandSony = brandRepository.save(Brand.builder().name("Sony").country("Japón").build());

        // 5. Etiquetas (6)
        Tag tagOferta = tagRepository.save(Tag.builder().name("Oferta").build());
        Tag tagNuevo = tagRepository.save(Tag.builder().name("Novedad").build());
        Tag tagGaming = tagRepository.save(Tag.builder().name("Gaming").build());
        Tag tagInalambrico = tagRepository.save(Tag.builder().name("Inalámbrico").build());
        Tag tagPro = tagRepository.save(Tag.builder().name("Profesional").build());
        Tag tagTopVentas = tagRepository.save(Tag.builder().name("Top Ventas").build());

        // 6. Productos (12)
        Product p1 = productRepository.save(Product.builder().name("MacBook Air M3").description("Portátil ligero 13 pulgadas").price(new BigDecimal("1299.00")).stock(15).category(catPortatiles).brand(brandApple).tags(Set.of(tagNuevo, tagPro)).build());
        Product p2 = productRepository.save(Product.builder().name("MacBook Pro 16").description("Potencia máxima para desarrollo").price(new BigDecimal("2799.00")).stock(8).category(catPortatiles).brand(brandApple).tags(Set.of(tagPro)).build());
        Product p3 = productRepository.save(Product.builder().name("Galaxy Book4").description("Portátil AMOLED ultrafino").price(new BigDecimal("1150.00")).stock(12).category(catPortatiles).brand(brandSamsung).tags(Set.of(tagOferta)).build());
        Product p4 = productRepository.save(Product.builder().name("iPhone 16 Pro").description("Smartphone con cámara triple").price(new BigDecimal("1219.00")).stock(25).category(catMoviles).brand(brandApple).tags(Set.of(tagNuevo, tagTopVentas)).build());
        Product p5 = productRepository.save(Product.builder().name("Galaxy S24 Ultra").description("Pantalla 6.8 pulgadas con S-Pen").price(new BigDecimal("1349.00")).stock(20).category(catMoviles).brand(brandSamsung).tags(Set.of(tagTopVentas, tagPro)).build());
        Product p6 = productRepository.save(Product.builder().name("Galaxy A55").description(null).price(new BigDecimal("399.00")).stock(40).category(catMoviles).brand(brandSamsung).tags(Set.of(tagOferta)).build());
        Product p7 = productRepository.save(Product.builder().name("Sony WH-1000XM5").description("Cancelación de ruido líder").price(new BigDecimal("329.00")).stock(30).category(catAudio).brand(brandSony).tags(Set.of(tagInalambrico, tagTopVentas)).build());
        Product p8 = productRepository.save(Product.builder().name("AirPods Pro 2").description("Auriculares intraurales USB-C").price(new BigDecimal("279.00")).stock(35).category(catAudio).brand(brandApple).tags(Set.of(tagInalambrico)).build());
        Product p9 = productRepository.save(Product.builder().name("Sony INZONE H9").description("Auriculares gaming inalámbricos").price(new BigDecimal("249.00")).stock(14).category(catAudio).brand(brandSony).tags(Set.of(tagGaming, tagInalambrico)).build());
        Product p10 = productRepository.save(Product.builder().name("Logitech MX Master 3S").description("Ratón ergonómico silencioso").price(new BigDecimal("109.00")).stock(50).category(catPerifericos).brand(brandLogitech).tags(Set.of(tagPro, tagInalambrico, tagTopVentas)).build());
        Product p11 = productRepository.save(Product.builder().name("Logitech G Pro X Superlight").description("Ratón ultraligero para esports").price(new BigDecimal("139.00")).stock(22).category(catPerifericos).brand(brandLogitech).tags(Set.of(tagGaming, tagInalambrico)).build());
        Product p12 = productRepository.save(Product.builder().name("Logitech G915 TKL").description("Teclado mecánico inalámbrico").price(new BigDecimal("199.00")).stock(10).category(catPerifericos).brand(brandLogitech).tags(Set.of(tagGaming, tagOferta)).build());

        // 7. Pedidos de ejemplo (2) para el usuario cliente
        OrderItem item1 = OrderItem.builder().product(p4).quantity(1).build();
        OrderItem item2 = OrderItem.builder().product(p8).quantity(2).build();
        orderService.crearPedido(cliente, List.of(item1, item2));

        OrderItem item3 = OrderItem.builder().product(p10).quantity(1).build();
        OrderItem item4 = OrderItem.builder().product(p7).quantity(1).build();
        Order segundoPedido = orderService.crearPedido(cliente, List.of(item3, item4));
        orderService.cambiarEstado(segundoPedido.getId(), OrderStatus.DELIVERED);
    }
}