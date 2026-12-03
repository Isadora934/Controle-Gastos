package controlegastos.menu;

import controlegastos.regrasnegocio.Conta;
import controlegastos.regrasnegocio.Titular;
import controlegastos.transacoes.Transacao;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {
    public static int lerInteiro(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    public static BigDecimal lerValor(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim().replace(',', '.');
            try {
                return new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número, por exemplo 12,50.");
            }
        }
    }

    public static void mostrarMenuPrincipal(Titular titular) {
            String menuInicial = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                O que deseja fazer hoje %s?
                
                1. Inserir Transação
                2. Atualizar Transação
                3. Remover Transacao
                4. Consultar Saldo
                5. Imprimir Extrato
                0. Sair
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """.formatted(titular.getNome());

            System.out.println(menuInicial);
    }

    public static void mostrarMenuNovaTransacoes(){
        String menuTransacoes = """
              ___________________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                Qual é o tipo de transação que você deseja fazer?
                
                1. Receita
                2. Despesa
                0. Voltar
              ___________________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;

        System.out.println(menuTransacoes);

    }

    public static void mostrarMenuAlterarTransacao(List<Transacao> extrato) {
        System.out.println("Digite o ID da transação que você deseja alterar:");
        imprimirExtrato(extrato);

    }

    public static void mostraMenuEscolhaModificacao(){
        String menuRemocao = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                O que você deseja alterar?
                
                1. Nome
                2. Valor
                3. Categoria
                4. Tipo
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;
        System.out.println(menuRemocao);
    }

    public static void imprimirExtrato(List<Transacao> extrato) {
        String cabecalho = """
                -----------------------------------------------------------------------------------
                %-4s %-9s %-25s %-15s %-10s %-10s
                -----------------------------------------------------------------------------------
                """.formatted("ID", "Tipo", "Nome", "Categoria", "Valor(R$)", "Saldo(R$)");
        System.out.print(cabecalho);
        BigDecimal saldoAtual = BigDecimal.ZERO;
        for (Transacao t : extrato) {
            saldoAtual = saldoAtual.add(t.calcularEfeitoSaldo());
            System.out.print(t); //chama o tostring especifico
            System.out.printf("    %-5.2f\n", saldoAtual);
        }
    }

    public static void mostrarMenuRemoverTransacao(List<Transacao> extrato) {
        System.out.println("Digite o ID da transação que você deseja remover");
        imprimirExtrato(extrato);
    }

    public static void mostrarMenuSaldo(Titular titular) {
        String menuGetSaldo = """
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              %-64s %10.2f
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              """.formatted("SALDO ATUAL", titular.getConta().getSaldo());
        System.out.println(menuGetSaldo);
    }

    public static void mostrarMenuSaldo(Conta conta) {
        String menuGetSaldo = """
              ___________________________________________________________________________________
              %-64s %12.2f
              """.formatted("SALDO FINAL", conta.getSaldo());
        System.out.println(menuGetSaldo);
    }
    private static void infoTitularExtrato(String nome){
        String infoTitular = """  
               ___________________________________________________________________________________
               -=-=-=-=-=-=-=-=-=-=-=-=-=-=- EXTRATO - %-11s -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
               """.formatted(nome);
        System.out.println(infoTitular);
    }

    public static void imprimirExtrato(Titular titular) {
        infoTitularExtrato(titular.getNome());
        imprimirExtrato(titular.getConta().extrato);
        mostrarMenuSaldo(titular.getConta());
    }

    public static void menuCadastroUp(){
        String menuCadastroUp = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                                      BEM VINDO AO CONTROLE DE GASTOS!
                """;
        System.out.println(menuCadastroUp);
    }

    public static void menuCadastroDw(){
        String menuCadastroDw = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;
        System.out.println(menuCadastroDw);
    }

}
