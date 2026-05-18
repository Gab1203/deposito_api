package org.deposito.dto;

import lombok.Builder;

import java.util.Date;

@Builder
public record ResponseDepositoDTO(
        Long id,
        String descricao,
        Double valor,
        Date data,
        String categoria
) {
}
