package RegrasNegocio;

import Interfaces.Menu;
import Interfaces.Metodos;

import java.util.Scanner;

public class Titular implements Menu, Metodos {
    Scanner sc = new Scanner(System.in);
    public Conta conta =  new Conta();

    private String nome;
    private String cpf;
    private String senha;

    private boolean possuiConta; // EXCEÇÕES
    private boolean senhaValida;
    private boolean cpfValido;

    public void abrirConta(){ // EXECEÇOES

        System.out.println("Informe seu nome: ");
        nome = sc.nextLine();
        System.out.println("Informe seu cpf: ");
        cpf = sc.nextLine();
        System.out.println("Crie uma senha: ");
        senha = sc.nextLine();
    }

    public void verificarCadastro(){
        System.out.println("Bem vindo ao sistema de contas " + nome + "!\n"
        + "Cpf: " + cpf + "\n" + "Senha: " + senha);
    }

    @Override
    public void menuInicial() {

        String menuInicial = """
                ___________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                O que deseja fazer hoje %s?
                
                1. Inserir Transação
                2. Atualizar Transação
                3. Remover Transacao
                4. Consultar Saldo
                5. Imprimir Extrato
                0. Sair
                ___________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """.formatted(nome);

        System.out.println(menuInicial);

    }

    @Override
    public int menuTransacoes(){
        String menuTransacoes = """
              ___________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                Qual é o tipo de transação que você deseja fazer?
                1. Receita
                2. Despesa
                0. Voltar
              ___________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;
        System.out.println(menuTransacoes);

        int escolha = sc.nextInt();
        return escolha;

    }

    @Override
    public int menuModificacao(){
        String menuRemocao = """
                ___________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                O que você deseja alterar?
                1. Nome
                2. Descrição
                3. Valor
                4. Categoria
                ___________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;
        System.out.println(menuRemocao);
        int escolha = sc.nextInt();

        return escolha;
    }

    @Override
    public void menuSaldo(){
        String menuGetSaldo = """
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                SALDO ATUAL: %30.2f
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              """.formatted(conta.getSaldo());
        System.out.println(menuGetSaldo);
    }

    public void menuSaldo(int a){
        String menuGetSaldo = """
              ___________________________________________________________________________
              %-65s %10.2f
              ___________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              """.formatted("SALDO FINAL", conta.getSaldo());
        System.out.println(menuGetSaldo);
    }

    @Override
    public void InicioExtrato(){
        String extrato = """
                ____________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
                                          EXTRATO - %s
                ----------------------------------------------------------------------------
                %-4s %-9s %-25s %-17s %-17s %-10s
                ----------------------------------------------------------------------------
                """.formatted(nome,"ID", "Tipo", "Nome", "Categoria", "Valor(R$)", "Saldo(R$)");

        System.out.print(extrato);
    }

}
