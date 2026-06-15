package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.relational.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoTreinoRepository
        extends JpaRepository<AlunoTreino, Long> {
}
