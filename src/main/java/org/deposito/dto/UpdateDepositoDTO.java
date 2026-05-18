package org.deposito.dto;

import lombok.Builder;

import java.util.Date;

@Builder
public record UpdateDepositoDTO(
        String descricao,
        Double valor,
        Date data,
        String categoria
) {
}
