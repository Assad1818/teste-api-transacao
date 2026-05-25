package com.guilhermeAssad.teste_api_transacao.modules.transacao;

import com.guilhermeAssad.teste_api_transacao.modules.estatistica.EstatisticaResponse;
import com.guilhermeAssad.teste_api_transacao.modules.transacao.TransacaoRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TransacaoService {

    private final List<TransacaoRequest> transacoes = new CopyOnWriteArrayList<>();

    public boolean adicionar(TransacaoRequest request) {
        OffsetDateTime agora = OffsetDateTime.now();

        if (request.dataHora().isAfter(agora)) {
            return false;
        }

        if (request.valor().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        transacoes.add(request);
        return true;
    }

    public void limpar() {
        transacoes.clear();
    }

    public EstatisticaResponse calcularEstatisticas() {
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(600);

        List<BigDecimal> valores = transacoes.stream()
                .filter(t -> t.dataHora().isAfter(limite))
                .map(TransacaoRequest::valor)
                .toList();

        if (valores.isEmpty()) {
            return EstatisticaResponse.vazia();
        }

        DoubleSummaryStatistics stats = valores.stream()
                .mapToDouble(BigDecimal::doubleValue)
                .summaryStatistics();

        return new EstatisticaResponse(
                stats.getCount(),
                BigDecimal.valueOf(stats.getSum()).setScale(2, RoundingMode.HALF_UP),
                BigDecimal.valueOf(stats.getAverage()).setScale(2, RoundingMode.HALF_UP),
                BigDecimal.valueOf(stats.getMin()).setScale(2, RoundingMode.HALF_UP),
                BigDecimal.valueOf(stats.getMax()).setScale(2, RoundingMode.HALF_UP)
        );
    }
}
