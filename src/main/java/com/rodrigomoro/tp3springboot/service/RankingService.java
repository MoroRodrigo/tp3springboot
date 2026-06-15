package com.rodrigomoro.tp3springboot.service;

import com.rodrigomoro.tp3springboot.dto.RankingDTO;
import com.rodrigomoro.tp3springboot.model.relational.AlunoTreino;
import com.rodrigomoro.tp3springboot.repository.AlunoTreinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RankingService {

    private final AlunoTreinoRepository repository;

    public List<RankingDTO> ranking() {

        Map<String, Long> ranking =
                repository.findAll()
                        .stream()
                        .filter(AlunoTreino::getConcluido)
                        .collect(Collectors.groupingBy(
                                at -> at.getAluno().getNome(),
                                Collectors.counting()
                        ));

        return ranking.entrySet()
                .stream()
                .sorted(Map.Entry.<String,Long>
                                comparingByValue()
                        .reversed())
                .map(r ->
                        new RankingDTO(
                                r.getKey(),
                                r.getValue()
                        ))
                .toList();
    }
}
