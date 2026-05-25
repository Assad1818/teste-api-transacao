package com.guilhermeAssad.teste_api_transacao.modules.transacao;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransacaoRequest(@NotNull BigDecimal valor, @NotNull OffsetDateTime dataHora) {
}
