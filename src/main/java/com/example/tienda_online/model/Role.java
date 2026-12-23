package com.example.tienda_online.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String name; // ADMIN, GESTOR, CLIENTE (o ROLE_ADMIN, etc. según Spring Security)

    @ManyToMany(mappedBy = "roles")
    @Builder.Default
    private Set<AppUser> users = new HashSet<>();
}