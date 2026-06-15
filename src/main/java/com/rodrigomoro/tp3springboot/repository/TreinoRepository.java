package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.relational.Treino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreinoRepository
        extends JpaRepository<Treino, Long> {
}
