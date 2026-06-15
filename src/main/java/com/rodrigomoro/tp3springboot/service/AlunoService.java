package com.rodrigomoro.tp3springboot.service;

import com.rodrigomoro.tp3springboot.dto.AlunoDTO;
import com.rodrigomoro.tp3springboot.model.relational.Aluno;
import com.rodrigomoro.tp3springboot.model.relational.Plano;
import com.rodrigomoro.tp3springboot.repository.AlunoRepository;
import com.rodrigomoro.tp3springboot.repository.PlanoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;

    public Aluno cadastrar(AlunoDTO dto) {

        Plano plano = planoRepository.findById(dto.getPlanoId())
                .orElseThrow();

        Aluno aluno = new Aluno();

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setAtivo(dto.getAtivo());
        aluno.setPlano(plano);

        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAtivos() {
        return alunoRepository.findByAtivoTrue();
    }
}
