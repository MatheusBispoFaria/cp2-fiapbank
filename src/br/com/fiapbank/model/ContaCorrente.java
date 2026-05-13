package br.com.fiapbank.model;

public class ContaCorrente extends Conta {

    public static final Dinheiro TAXA_SAQUE = new Dinheiro("2.50");

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, 2.50);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        if (this.saldo.ehMaiorOuIgual(TAXA_SAQUE)) {
            this.saldo = this.saldo.subtrair(TAXA_SAQUE);
            this.registrarMovimentacao(TAXA_SAQUE, TipoMovimentacao.TAXA);
        }

    }
}
