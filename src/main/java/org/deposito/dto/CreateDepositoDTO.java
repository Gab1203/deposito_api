package org.deposito.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Builder;

import java.util.Date;
@Builder
public record CreateDepositoDTO(
        String descricao,
        Double valor,
        Date data,
        String categoria
) {
}
