package com.guilhermeAssad.teste_api_transacao.modules.transacao;

import com.guilhermeAssad.teste_api_transacao.modules.estatistica.EstatisticaResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class TransacaoController {

    private final TransacaoService transacaoService;


    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/transacao")
    public ResponseEntity<Void> receberTransacao(@Valid @RequestBody TransacaoRequest request) {
        boolean aceita = transacaoService.adicionar(request);
        if (!aceita) {
            return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.status(201).build();
    }

    @DeleteMapping("/transacao")
    public ResponseEntity<Void> limparTransacoes() {
        transacaoService.limpar();
        return ResponseEntity.ok().build();
    }


    @GetMapping("/estatistica")
    public ResponseEntity<EstatisticaResponse> obterEstatisticas() {
        return ResponseEntity.ok(transacaoService.calcularEstatisticas());
    }
}