package com.example.tienda_online.service;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.AppUser;
import com.example.tienda_online.model.Role;
import com.example.tienda_online.repository.AppUserRepository;
import com.example.tienda_online.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AppUserService {

    private final AppUserRepository repository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository repository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<AppUser> findAll() {
        return repository.findAll();
    }

    public AppUser findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public AppUser findByUsername(String username) {
        return repository.findByUsername(username).orElse(null);
    }

    public AppUser save(AppUser appUser) {
        return repository.save(appUser);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Alta de cliente con validación de duplicados, rol CLIENTE y hash BCrypt
    public AppUser registrarCliente(AppUser user) {
        if (repository.existsByUsername(user.getUsername())) {
            throw new BusinessException("El nombre de usuario ya está en uso");
        }
        if (repository.existsByEmail(user.getEmail())) {
            throw new BusinessException("El correo electrónico ya está registrado");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(true);

        Role rolCliente = roleRepository.findByName("CLIENTE")
                .orElseThrow(() -> new BusinessException("No existe el rol CLIENTE en la base de datos"));
        user.setRoles(new HashSet<>(Set.of(rolCliente)));

        return repository.save(user);
    }

    // Cambiar roles desde el panel de administración
    public void cambiarRoles(Long userId, List<Long> roleIds) {
        AppUser user = repository.findById(userId)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));

        if (roleIds == null || roleIds.isEmpty()) {
            throw new BusinessException("El usuario debe tener al menos un rol asignado");
        }

        Set<Role> nuevosRoles = new HashSet<>(roleRepository.findAllById(roleIds));
        user.setRoles(nuevosRoles);
        repository.save(user);
    }

    // Activar o desactivar cuenta
    public void toggleActivo(Long userId) {
        AppUser user = repository.findById(userId)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));
        user.setEnabled(!user.isEnabled());
        repository.save(user);
    }
}