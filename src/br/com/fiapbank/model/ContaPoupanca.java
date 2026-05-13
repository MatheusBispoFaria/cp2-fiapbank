package br.com.fiapbank.model;

import java.math.BigDecimal;


public class ContaPoupanca extends Conta {

    public static final Double TAXA_RENDIMENTO = 0.005;

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {

        super(cliente, contaAcesso, saldoInicial, 0.0);
    }

    @Override
    protected void aplicarRegraDeTaxa() {

    }

    public void renderJuros() {

        BigDecimal multiplicador = new BigDecimal(TAXA_RENDIMENTO.toString());
        BigDecimal valorJuros = this.saldo.getValor().multiply(multiplicador);

        Dinheiro rendimento = new Dinheiro(valorJuros);

        this.saldo = this.saldo.somar(rendimento);

        this.registrarMovimentacao(rendimento, TipoMovimentacao.RENDIMENTO);
    }
}
