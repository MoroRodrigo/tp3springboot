package com.rodrigomoro.tp3springboot.service;

import com.rodrigomoro.tp3springboot.dto.TreinoDTO;
import com.rodrigomoro.tp3springboot.model.relational.Instrutor;
import com.rodrigomoro.tp3springboot.model.relational.Treino;
import com.rodrigomoro.tp3springboot.repository.InstrutorRepository;
import com.rodrigomoro.tp3springboot.repository.TreinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;

    public Treino cadastrar(TreinoDTO dto) {

        Instrutor instrutor =
                instrutorRepository.findById(dto.getInstrutorId())
                        .orElseThrow();

        Treino treino = new Treino();

        treino.setNomeTreino(dto.getNomeTreino());
        treino.setFocoPrincipal(dto.getFocoPrincipal());
        treino.setInstrutor(instrutor);

        return treinoRepository.save(treino);
    }
}
