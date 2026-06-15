package com.rodrigomoro.tp3springboot.controller;

import com.rodrigomoro.tp3springboot.dto.RankingDTO;
import com.rodrigomoro.tp3springboot.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ranking")
@RequiredArgsConstructor
public class RankingController {

    private final RankingService service;

    @GetMapping
    public List<RankingDTO> ranking() {

        return service.ranking();
    }
}
