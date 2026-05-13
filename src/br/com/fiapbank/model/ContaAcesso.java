package br.com.fiapbank.model;

import java.util.Objects;


public class ContaAcesso {
    public static final Integer MAXIMO_TENTATIVAS = 3;
    private String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = Boolean.FALSE;
    }

    public Boolean autenticar(String senhaDigitada) {
        if (this.bloqueado) {
            return Boolean.FALSE;
        }
        if (this.senha.equals(senhaDigitada)) {
            this.resetarTentativas();
            return Boolean.TRUE;
        } else {
            this.tentativas++;
            if (this.tentativas.equals(MAXIMO_TENTATIVAS)) {
                this.bloqueado = Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    }

    public Boolean isBloqueado() {
        return this.bloqueado;
    }

    public void resetarTentativas() {
        this.tentativas = 0;
    }

    // Getter

    public String getSenha() {
        return senha;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaAcesso that = (ContaAcesso) obj;
        return Objects.equals(senha, that.senha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha);
    }
}