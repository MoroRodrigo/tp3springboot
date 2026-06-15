package com.rodrigomoro.tp3springboot.controller;

import com.rodrigomoro.tp3springboot.dto.AvaliacaoFisicaDTO;
import com.rodrigomoro.tp3springboot.model.mongo.AvaliacaoFisica;
import com.rodrigomoro.tp3springboot.service.AvaliacaoFisicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
@RequiredArgsConstructor
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService service;

    @PostMapping
    public AvaliacaoFisica salvar(
            @RequestBody AvaliacaoFisicaDTO dto) {

        return service.salvar(dto);
    }

    @GetMapping("/{alunoId}")
    public List<AvaliacaoFisica> listar(
            @PathVariable Long alunoId) {

        return service.buscarAluno(alunoId);
    }
}
