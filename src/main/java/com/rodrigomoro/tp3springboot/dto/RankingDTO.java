package com.rodrigomoro.tp3springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RankingDTO {

    private String nomeAluno;
    private Long quantidadeTreinos;
}
