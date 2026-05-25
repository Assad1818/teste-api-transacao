package com.guilhermeAssad.teste_api_transacao.modules.estatistica;

import java.math.BigDecimal;

public record EstatisticaResponse(long count,
                                  BigDecimal sum,
                                  BigDecimal avg,
                                  BigDecimal min,
                                  BigDecimal max) {
    public static EstatisticaResponse vazia(){
        return new EstatisticaResponse(0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
    }
}
