package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;

public class AutorizacaoService {
    private Conta conta;

    public AutorizacaoService(Conta conta) {
        this.conta = conta;
    }

    public Boolean autorizar(String senha) {
        if (this.conta != null && this.conta.getContaAcesso() != null) {
            return this.conta.getContaAcesso().autenticar(senha);
        }
        return Boolean.FALSE;
    }
}
