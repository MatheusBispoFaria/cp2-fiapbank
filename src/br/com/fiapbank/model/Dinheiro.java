package br.com.fiapbank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;


public class Dinheiro {
    private final BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        this.valor = valor != null ? valor : BigDecimal.ZERO;
    }

    public Dinheiro(String valor) {
        this.valor = new BigDecimal(valor);
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(this.valor.add(outro.getValor()));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(this.valor.subtract(outro.getValor()));
    }

    public Boolean ehMaiorOuIgual(Dinheiro outro) {
        return this.valor.compareTo(outro.getValor()) >= 0;
    }

    public Boolean ehMaiorQueZero() {
        return this.valor.compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) obj;
        return valor.compareTo(dinheiro.valor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return "R$ " + valor.setScale(2, RoundingMode.HALF_UP).toString();
    }
}
