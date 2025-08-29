package com.example.catalogue.controller;

import com.example.catalogue.model.Usuario;
import com.example.catalogue.service.UsuarioService;
import com.example.catalogue.util.JwtUtil;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    public UsuarioController(UsuarioService usuarioService, JwtUtil jwtUtil) {
        this.usuarioService = usuarioService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/registra")
    public ResponseEntity<?> registra(@RequestBody Usuario u) {
        try {
            Usuario saved = usuarioService.registra(u);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("id", saved.getId(), "email", saved.getEmail()));
        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Email já cadastrado"));
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "Erro interno"));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String senha = payload.get("senha");

        if (email == null || senha == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "email e senha são obrigatórios"));
        }

        try {
            return usuarioService.login(email, senha)
                    .map(user -> {
                        try {
                            String token = jwtUtil.generateToken(user.getEmail());
                            return ResponseEntity.ok(Map.of("token", token));
                        } catch (RuntimeException rex) {
                            rex.printStackTrace();
                            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                    .body(Map.of("error", "Erro ao gerar token"));
                        }
                    })
                    .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Credenciais inválidas")));
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "Erro durante login"));
        }
    }
}
