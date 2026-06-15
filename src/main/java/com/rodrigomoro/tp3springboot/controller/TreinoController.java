package com.rodrigomoro.tp3springboot.controller;

import com.rodrigomoro.tp3springboot.dto.TreinoDTO;
import com.rodrigomoro.tp3springboot.model.relational.Treino;
import com.rodrigomoro.tp3springboot.service.TreinoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/treinos")
@RequiredArgsConstructor
public class TreinoController {

    private final TreinoService service;

    @PostMapping
    public Treino cadastrar(
            @RequestBody TreinoDTO dto) {

        return service.cadastrar(dto);
    }
}
