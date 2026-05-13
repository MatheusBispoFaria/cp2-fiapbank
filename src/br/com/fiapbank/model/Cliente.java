package br.com.fiapbank.model;

import java.util.Objects;

public class Cliente extends BaseEntity {
    private String nomeCompleto;

    public Cliente(String nomeCompleto) {
        super();
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("O cliente deve possuir um nome completo.");
        }
        this.nomeCompleto = nomeCompleto.trim();
    }

    public String obterPrimeiroNome() {
        if (this.nomeCompleto == null || this.nomeCompleto.isEmpty()) {
            return "Usuário";
        }
        return this.nomeCompleto.split(" ")[0];
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Cliente cliente = (Cliente) obj;
        return Objects.equals(nomeCompleto, cliente.nomeCompleto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nomeCompleto);
    }
}