package com.rodrigomoro.tp3springboot.controller;

import com.rodrigomoro.tp3springboot.dto.AlunoDTO;
import com.rodrigomoro.tp3springboot.model.relational.Aluno;
import com.rodrigomoro.tp3springboot.service.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService service;

    @PostMapping
    public Aluno cadastrar(
            @RequestBody AlunoDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping("/ativos")
    public List<Aluno> listarAtivos() {

        return service.listarAtivos();
    }
}
