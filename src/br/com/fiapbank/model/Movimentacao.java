package br.com.fiapbank.model;

import java.time.LocalDateTime;
import java.util.Objects;


public class Movimentacao extends BaseEntity {
    private LocalDateTime dataHora;
    private Dinheiro valor;
    private TipoMovimentacao tipo;

    public Movimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        super();
        this.dataHora = LocalDateTime.now();
        this.valor = valor;
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Dinheiro getValor() {
        return valor;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Movimentacao that = (Movimentacao) obj;
        return Objects.equals(dataHora, that.dataHora) &&
                Objects.equals(valor, that.valor) &&
                tipo == that.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), dataHora, valor, tipo);
    }
}
