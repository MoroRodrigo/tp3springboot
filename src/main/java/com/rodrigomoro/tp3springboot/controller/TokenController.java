package com.rodrigomoro.tp3springboot.controller;

import com.rodrigomoro.tp3springboot.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/token")
@RequiredArgsConstructor
public class TokenController {

    private final TokenService service;

    @PostMapping("/{alunoId}")
    public String gerar(
            @PathVariable Long alunoId) {

        return service.gerarToken(alunoId);
    }

    @GetMapping("/{token}")
    public boolean validar(
            @PathVariable String token) {

        return service.validarToken(token);
    }
}
