package com.rodrigomoro.tp3springboot.repository;

import com.rodrigomoro.tp3springboot.model.relational.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrutorRepository
        extends JpaRepository<Instrutor, Long> {
}
