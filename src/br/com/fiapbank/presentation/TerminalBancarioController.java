package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.model.Movimentacao;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;


public class TerminalBancarioController {
    private ContaService contaService;
    private AutorizacaoService autorizacaoService;
    private Scanner scanner;

    public TerminalBancarioController(ContaService contaService, AutorizacaoService autorizacaoService) {
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.scanner = new Scanner(System.in);
    }

    public String obterSenhaForte() {
        System.out.println("\nCadastro de Senha Forte\n" +
                "- Requisitos:\n" +
                "- No mínimo 8 Caracteres\n" +
                "- Ao menos um Número\n" +
                "- Ao menos uma Letra Maiúscula\n" +
                "- Ao menos um Caractere Especial\n");

        while (true) {
            System.out.print("Crie uma Senha: ");
            String senha = this.scanner.nextLine();

            if (senha.length() < 8) continue;

            Boolean num = Boolean.FALSE;
            Boolean mai = Boolean.FALSE;
            Boolean esp = Boolean.FALSE;

            for (Character c : senha.toCharArray()) {
                if (Character.isDigit(c)) num = Boolean.TRUE;
                else if (Character.isUpperCase(c)) mai = Boolean.TRUE;
                else if ("!@#$%^&*()-_+=?><".contains(c.toString())) esp = Boolean.TRUE;
            }

            if (num && mai && esp) {
                System.out.println("Senha cadastrada com sucesso!");
                return senha;
            } else {
                System.out.println("[AVISO] A senha não atende a todos os requisitos. Tente novamente.\n");
            }
        }
    }

    public void exibirMenuPrincipal() {

        // 1. Nome por Segurança
        String primeiroNome = "Usuário";

        if (this.contaService != null && this.contaService.obterCliente() != null){
            primeiroNome = this.contaService.obterCliente().obterPrimeiroNome();
        }

        System.out.println("\nUsuário: " + primeiroNome);

        Integer tentativas = 0;
        Boolean autenticado = Boolean.FALSE;

        while (tentativas < 3 && !autenticado) {
            System.out.print("Senha: ");
            String senhaDigitada = this.scanner.nextLine();

            autenticado = this.autorizacaoService.autorizar(senhaDigitada);

            if (autenticado) {
                System.out.println("\nSeja bem-vindo ao Sistema do FIAP Bank, " + primeiroNome + "!");
            } else {
                tentativas++;
                System.out.println("Senha Incorreta!");
            }
        }

        if (!autenticado) {
            System.out.println("Acesso Bloqueado!");
            this.scanner.close();
            return;
        }

        Integer opcao = 0;

        while (!opcao.equals(5)) {
            System.out.println("\nMENU PRINCIPAL");
            System.out.println("---------------------------------\n");
            System.out.println("[ 1 ] Consultar Saldo");
            System.out.println("[ 2 ] Fazer Depósito");
            System.out.println("[ 3 ] Fazer Saque");
            System.out.println("[ 4 ] Histórico de Movimentações");
            System.out.println("[ 5 ] Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.valueOf(this.scanner.nextLine());

                if (opcao.equals(1)) {
                    this.exibirSaldo();
                } else if (opcao.equals(2)) {
                    this.realizarDeposito();
                } else if (opcao.equals(3)) {
                    this.realizarSaque();
                } else if (opcao.equals(4)) {
                    this.exibirMovimentacoes();
                } else if (opcao.equals(5)) {
                    System.out.println("\nSessão encerrada com sucesso. Obrigado por utilizar o FIAP Bank ATM!");
                } else {
                    System.out.println("[AVISO] Opção inválida. Escolha entre 1 e 5.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("[ERRO] Entrada inválida. Digite apenas números.");
            }
        }

        this.scanner.close();
    }

    public void exibirSaldo() {
        System.out.println("\n[SALDO ATUAL]: " + this.contaService.obterSaldo().toString());
    }

    public void realizarDeposito() {
        System.out.print("\nDigite o valor do depósito (Ex: 200.00): ");
        try {
            String entrada = this.scanner.nextLine().replace(",", ".");
            Dinheiro valor = new Dinheiro(entrada);
            this.contaService.realizarDeposito(valor);
            System.out.println("[SUCESSO] Depósito efetuado com sucesso!");
        } catch (Exception ex) {
            System.out.println("[ERRO] Não foi possível concluir o depósito: " + ex.getMessage());
        }
    }

    public void realizarSaque() {
        System.out.print("\nDigite o valor do saque (Ex: 50.00): ");
        try {
            String entrada = this.scanner.nextLine().replace(",", ".");
            Dinheiro valor = new Dinheiro(entrada);
            this.contaService.realizarSaque(valor);
            System.out.println("[SUCESSO] Saque autorizado e liberado!");
        } catch (Exception ex) {
            System.out.println("[ERRO] Falha no saque: " + ex.getMessage());
        }
    }

    public void exibirMovimentacoes() {
        System.out.println("\n------- HISTÓRICO DE MOVIMENTAÇÕES -------");
        List<Movimentacao> historico = this.contaService.obterMovimentacoes();

        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação registrada até o momento.");
            return;
        }

        // Formatação estrita exigida no PDF
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        for (Movimentacao mov : historico) {
            String dataHora = mov.getDataHora().format(formatador);
            System.out.printf("[%s] %s - %s\n", dataHora, mov.getTipo(), mov.getValor().toString());
        }
        System.out.println("------------------------------------------");
    }
}