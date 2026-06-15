package com.rodrigomoro.tp3springboot.service;

import com.rodrigomoro.tp3springboot.dto.AvaliacaoFisicaDTO;
import com.rodrigomoro.tp3springboot.model.mongo.AvaliacaoFisica;
import com.rodrigomoro.tp3springboot.repository.AvaliacaoFisicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository repository;

    public AvaliacaoFisica salvar(
            AvaliacaoFisicaDTO dto) {

        AvaliacaoFisica avaliacao =
                new AvaliacaoFisica();

        avaliacao.setAlunoId(dto.getAlunoId());
        avaliacao.setPeso(dto.getPeso());
        avaliacao.setAltura(dto.getAltura());
        avaliacao.setPercentualGordura(
                dto.getPercentualGordura());

        avaliacao.setAnotacoesMedicas(
                dto.getAnotacoesMedicas());

        return repository.save(avaliacao);
    }

    public List<AvaliacaoFisica> buscarAluno(
            Long alunoId) {

        return repository.findByAlunoId(alunoId);
    }
}
