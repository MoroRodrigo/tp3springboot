package com.rodrigomoro.tp3springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlunoDTO {

    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private Boolean ativo;
    private Long planoId;

}
