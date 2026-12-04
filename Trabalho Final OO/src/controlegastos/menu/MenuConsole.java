package controlegastos.menu;

import controlegastos.excecoes.AcaoInvalidaException;
import controlegastos.regrasnegocio.Conta;
import controlegastos.regrasnegocio.Titular;
import controlegastos.transacoes.Transacao;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    private static final String linha = "-";
    private static final String linha2 = "-=";
    private static final String linha3 = "_";
    private static final String linha4 = " ";

    static int lerInteiro(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    static BigDecimal lerValor(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim().replace(',', '.');
            try {
                return new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número, por exemplo 12,50.");
            }
        }
    }

    static void mostrarMenuPrincipal(Titular titular) {
            String menuInicial ="""
                O que deseja fazer hoje %s?
                
                1. Inserir Transação
                2. Atualizar Transação
                3. Remover Transação
                4. Consultar Saldo
                5. Imprimir Extrato
                0. Sair
                """.formatted(titular.getNome());

            System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + menuInicial
                               + linha3.repeat(120) + "\n" + linha2.repeat(60));
    }

    static void mostrarMenuNovaTransacoes(){
        String menuTransacoes = """
                Qual é o tipo de transação que deseja fazer? Digite 0 para voltar.
              
                1. Receita
                2. Despesa
                0. Voltar
              """;

        System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + menuTransacoes
                           + linha3.repeat(120) + "\n" + linha2.repeat(60));

    }


    static void mostrarMenuAlterarTransacao(List<Transacao> extrato) throws AcaoInvalidaException {
        ControladorMenu.validarExtrato(extrato);
        System.out.println("Digite o ID da transação que você deseja alterar. Digite 0 para voltar. ");
        imprimirExtrato(extrato);

    }

    static void mostrarCategoria(int a) {
        if (a == 1) {
            String receita = "Defina a Categoria:\n" +"""
                    1. SALÁRIO                 6.BONUS
                    2. HONORÁRIO               7.PENSÃO
                    3. RENDIMENTO              8.COMISSÃO
                    4. DÉCIMO TERCEIRO         9.MESADA
                    5. HORA EXTRA              10.OUTROS
                    """;
            System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n"
                    + receita + linha3.repeat(120) + "\n" + linha2.repeat(60));

        }else if (a == 2){
            String despesa = """
                    1. LUZ                     6.TRANSPORTE
                    2. MORADIA                 7.SAÚDE
                    3. ÁGUA                    8.EDUCAÇÃO
                    4. COMUNICAÇÃO             9.LAZER
                    5. ALIMENTAÇÃO             10.OUTROS
                    """;
            System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + despesa
                    + linha3.repeat(120) + "\n" + linha2.repeat(60));
        }
    }

    static void mostraMenuEscolhaModificacao(){
        String menuRemocao = """
                Informe o que deseja alterar? Digite 0 para voltar.
                
                1. Nome
                2. Valor
                3. Descrição
                4. Categoria
                5. Tipo
                0. Voltar
                """;
        System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + menuRemocao
                           + linha3.repeat(120) + "\n" + linha2.repeat(60));
    }

    static void mostrarMenuRemoverTransacao(List<Transacao> extrato) throws AcaoInvalidaException {
        ControladorMenu.validarExtrato(extrato);
        System.out.println("Digite o ID da transação que deseja remover. Digite 0 para voltar.");
        imprimirExtrato(extrato);
    }

    static void mostrarMenuSaldo(Titular titular) {
        String saldo = """
                SALDO ATUAL: R$ %.2f
                """.formatted(titular.getConta().getSaldo());

        System.out.println(linha3.repeat(120)  + "\n" + saldo);
    }

    static void mostrarMenuSaldo(Conta conta) {
        String saldo = """
                SALDO FINAL: R$ %.2f
                """.formatted(conta.getSaldo());

        System.out.println(linha3.repeat(120)  + "\n" + saldo + "\n");
    }

    private static void infoTitularExtrato(String nome){
        String infoTitular = """
                %17S - %-19S\
                """.formatted("EXTRATO", nome) + linha2.repeat(20) ;

        System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(20) +" "+ infoTitular);
    }

    static void imprimirExtrato(Titular titular) throws AcaoInvalidaException {
        ControladorMenu.validarExtrato(titular.getConta().extrato);
        infoTitularExtrato(titular.getNome());
        imprimirExtrato(titular.getConta().extrato);
        mostrarMenuSaldo(titular.getConta());
    }

    static void imprimirExtrato(List<Transacao> extrato) {
        String info = """
                %-13s %-4s %-9s %-25s %-25s %-15s %-11s %-7s
                """.formatted("Data","ID", "Tipo", "Nome","Descrição", "Categoria", "Valor(R$)", "Saldo(R$)");

        String cabecalho = linha.repeat(120) + "\n" + info + linha.repeat(120) + "\n";

        System.out.print(cabecalho);

        // Coloca o saldo atualizado a cada nova transação diretamente por aqui

        BigDecimal saldoAtual = BigDecimal.ZERO;
        for (Transacao t : extrato) {
            saldoAtual = saldoAtual.add(t.calcularEfeitoSaldo());
            System.out.print(t); //chama o tostring especifico
            System.out.printf("    %-5.2f\n", saldoAtual);
        }
    }

    static void menuCadastroUp(){
        System.out.println(linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n"
                           + linha4.repeat(44) + "BEM VINDO AO CONTROLE DE GASTOS!" + "\n");
    }

}
