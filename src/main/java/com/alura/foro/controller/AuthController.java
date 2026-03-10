package com.alura.foro.controller;

import com.alura.foro.domain.Usuario;
import com.alura.foro.dto.DatosLogin;
import com.alura.foro.dto.DatosTokenJWT;
import com.alura.foro.repository.UsuarioRepository;
import com.alura.foro.security.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final UsuarioRepository repository;
    private final TokenService tokenService;

    public AuthController(UsuarioRepository repository, TokenService tokenService) {
        this.repository = repository;
        this.tokenService = tokenService;
    }

    @PostMapping
    public DatosTokenJWT login(@RequestBody DatosLogin datos) {

        Usuario usuario = repository.findByLogin(datos.login());

        if (usuario != null && usuario.getPassword().equals(datos.password())) {

            String token = tokenService.generarToken(usuario);

            return new DatosTokenJWT(token);
        }

        throw new RuntimeException("Credenciales incorrectas");
    }
}