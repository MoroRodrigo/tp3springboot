package com.rodrigomoro.tp3springboot.runner;

import com.rodrigomoro.tp3springboot.model.relational.Instrutor;
import com.rodrigomoro.tp3springboot.model.relational.Plano;
import com.rodrigomoro.tp3springboot.repository.InstrutorRepository;
import com.rodrigomoro.tp3springboot.repository.PlanoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;

    @Override
    public void run(String... args) {

        Plano basico =
                new Plano(null,"Básico",99.90);

        Plano premium =
                new Plano(null,"Premium",199.90);

        planoRepository.save(basico);
        planoRepository.save(premium);

        Instrutor instrutor1 =
                new Instrutor(null,
                        "Carlos Silva",
                        "12345-G");

        Instrutor instrutor2 =
                new Instrutor(null,
                        "Ana Souza",
                        "67890-G");

        instrutorRepository.save(instrutor1);
        instrutorRepository.save(instrutor2);
    }
}
