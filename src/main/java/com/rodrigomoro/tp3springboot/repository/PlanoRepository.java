package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.relational.Plano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanoRepository
        extends JpaRepository<Plano, Long> {
}
