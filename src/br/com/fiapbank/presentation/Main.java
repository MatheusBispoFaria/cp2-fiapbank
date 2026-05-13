package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.ContaFactory;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.model.Cliente;
import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;
import br.com.fiapbank.model.Dinheiro;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Inicializa o Scanner unicamente para a fase de boas-vindas e cadastro inicial
        Scanner inputSetup = new Scanner(System.in);

        System.out.println("\n[FIAP BANK ATM (VERSÃO BETA)]");
        System.out.println("---------------------------------\n");
        System.out.print("Digite seu Nome Completo para abertura da conta: ");
        String nomeCompleto = inputSetup.nextLine();

        // 2. Instancia a Entidade Cliente garantindo o construtor blindado
        Cliente cliente = new Cliente(nomeCompleto);

        // 3. Cria um Controller temporário apenas para colher a Senha Forte com a sua lógica
        TerminalBancarioController setupController = new TerminalBancarioController(null, null);
        String senhaForte = setupController.obterSenhaForte();

        // 4. Instancia o Value Object de Acesso com a senha forte validada
        ContaAcesso contaAcesso = new ContaAcesso(senhaForte);
        Dinheiro saldoInicial = new Dinheiro("0.0");

        // 5. Utiliza a Factory em Singleton para criar polimorficamente uma Conta Corrente
        Conta contaBancaria = ContaFactory.getInstance().criarContaCorrente(cliente, contaAcesso, saldoInicial);

        // 6. Salva a conta no repositório da infraestrutura
        ContaRepository repository = new ContaRepository();
        repository.salvar(contaBancaria);

        // 7. Injeta as dependências nos Serviços da Aplicação
        ContaService contaService = new ContaService(contaBancaria);
        AutorizacaoService autorizacaoService = new AutorizacaoService(contaBancaria);

        // 8. Transfere o controle definitivo para a camada de Apresentação
        TerminalBancarioController terminal = new TerminalBancarioController(contaService, autorizacaoService);
        terminal.exibirMenuPrincipal();
    }
}