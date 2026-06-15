package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.mongo.AvaliacaoFisica;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AvaliacaoFisicaRepository
        extends MongoRepository<AvaliacaoFisica, String> {

    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}
