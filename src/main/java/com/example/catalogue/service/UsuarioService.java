package com.example.catalogue.service;

import com.example.catalogue.model.Usuario;
import com.example.catalogue.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registra(Usuario u) {
        u.setSenha(passwordEncoder.encode(u.getSenha()));
        return repo.save(u);
    }

    public Optional<Usuario> login(String email, String rawPassword) {
        return repo.findByEmail(email)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getSenha()));
    }
}
