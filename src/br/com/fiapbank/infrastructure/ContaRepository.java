package br.com.fiapbank.infrastructure;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import br.com.fiapbank.model.Conta;

public class ContaRepository {
    private final Map<UUID, Conta> bancoDeDadosEmMemoria;

    public ContaRepository() {
        this.bancoDeDadosEmMemoria = new HashMap<>();
    }

    public void salvar(Conta conta) {
        if (conta != null && conta.getId() != null) {
            this.bancoDeDadosEmMemoria.put(conta.getId(), conta);
        }
    }

    public Conta buscarPorId(UUID id) {
        return this.bancoDeDadosEmMemoria.get(id);
    }
}
