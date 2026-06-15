package com.rodrigomoro.tp3springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TreinoDTO {

    private String nomeTreino;
    private String focoPrincipal;
    private Long instrutorId;

}
