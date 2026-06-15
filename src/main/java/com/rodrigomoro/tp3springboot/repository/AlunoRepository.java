package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.relational.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlunoRepository
        extends JpaRepository<Aluno, Long> {

    List<Aluno> findByAtivoTrue();
}
