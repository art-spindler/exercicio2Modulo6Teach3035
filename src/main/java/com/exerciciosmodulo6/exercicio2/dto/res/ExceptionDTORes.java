package com.exerciciosmodulo6.exercicio2.dto.res;

import java.time.LocalDateTime;

public record ExceptionDTORes(
        int status,
        String erro,
        String mensagem,
        LocalDateTime dataHora
) {
}
