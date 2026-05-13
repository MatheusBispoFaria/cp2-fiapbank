package br.com.fiapbank.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public abstract class Conta extends BaseEntity {

    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    public Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial, Double taxaMensal) {
        super();
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;

        this.saldo = saldoInicial != null ? saldoInicial : new Dinheiro("0.00");
        this.taxa = taxaMensal;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();

        this.movimentacoes = new ArrayList<>();
    }

    public void realizarDeposito(Dinheiro valor) {

        if (valor == null || !valor.ehMaiorQueZero()) {
            throw new IllegalArgumentException("O valor do depósito deve ser estritamente positivo.");
        }
        this.depositar(valor);
        this.registrarMovimentacao(valor, TipoMovimentacao.DEPOSITO);
    }


    public void realizarSaque(Dinheiro valor) {

        if (valor == null || !valor.ehMaiorQueZero()) {
            throw new IllegalArgumentException("O valor do saque deve ser estritamente positivo.");
        }

        // 1. Verificar e validar saldo suficiente
        if (!this.saldo.ehMaiorOuIgual(valor)) {
            throw new RuntimeException("Transação recusada: Saldo insuficiente para realizar a operação.");
        }

        // 2. Debitar o valor da conta
        this.sacar(valor);

        // 3. Criar movimentação com o tipo "SAQUE"
        this.registrarMovimentacao(valor, TipoMovimentacao.SAQUE);

        // 4. Cobrar taxa específica delegada polimorficamente para as subclasses
        this.aplicarRegraDeTaxa();
    }

    private void depositar(Dinheiro valor) {
        // Operação segura utilizando a imutabilidade do Value Object Dinheiro
        this.saldo = this.saldo.somar(valor);
    }

    private void sacar(Dinheiro valor) {
        this.saldo = this.saldo.subtrair(valor);
    }

    protected void registrarMovimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        Movimentacao movimentacao = new Movimentacao(valor, tipo);
        this.movimentacoes.add(movimentacao);
    }

    protected abstract void aplicarRegraDeTaxa();

    // Getters

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public Double getTaxa() {
        return taxa;
    }

    public List<Movimentacao> getMovimentacoes() {
        return movimentacoes;
    }
}
