package RegrasNegocio;

import Excecoes.CategoriaNaoDefinidaException;
import Excecoes.NomeInvalidoOuNuloException;
import Excecoes.SaldoInsuficienteException;
import Excecoes.ValorInvalidoException;
import Interfaces.Menu;
import Interfaces.Metodos;

import java.math.BigDecimal;
import java.util.Scanner;

import static Transacoes.Main.acharTransacao;

public class Titular implements Menu, Metodos {
    Scanner sc = new Scanner(System.in);
    protected Conta conta = new Conta();

    private static String nome;
    private String cpf;
    private String senha;

    private boolean possuiConta; // EXCEÇÕES
    private boolean senhaValida;
    private boolean cpfValido;

    public Conta getConta() {
        return conta;
    }

    public void abrirConta() {

        // EXECEÇOES

        String menuCadastroUp = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                                      BEM VINDO AO CONTROLE DE GASTOS!
                """;

        String menuCadastroDw = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;

        System.out.println(menuCadastroUp);
        System.out.println("Informe seu nome: ");
        nome = sc.nextLine();
        System.out.println("Informe seu cpf: ");
        cpf = sc.nextLine();
        System.out.println("Crie uma senha: ");
        senha = sc.nextLine();
        System.out.println(menuCadastroDw);

    }

    public void verificarCadastro(){

    }

    public String getNome() {
        return nome;
    }

    @Override
    public void menuInicial() {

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
                """.formatted(nome);

        System.out.println(menuInicial);

    }

    @Override
    public int menuTransacoes(){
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

        int escolha = sc.nextInt();
        return escolha;

    }

    @Override
    public int menuModificacao(){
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
        int escolha = sc.nextInt();

        return escolha;
    }

    @Override
    public void menuSaldo(){
        String menuGetSaldo = """
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              %-64s %10.2f
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              """.formatted("SALDO ATUAL", conta.getSaldo());
        System.out.println(menuGetSaldo);
    }

    public void menuSaldo(int a){
        String menuGetSaldo = """
              ___________________________________________________________________________________
              %-64s %12.2f
              """.formatted("SALDO FINAL", conta.getSaldo());
        System.out.println(menuGetSaldo);
    }

    public void infoTitularExtrato(String nome){
        String infoTitular = """  
               ___________________________________________________________________________________
               -=-=-=-=-=-=-=-=-=-=-=-=-=-=- EXTRATO - %-11s -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
               """.formatted(nome);
        System.out.println(infoTitular);
    }

    @Override
    public void infoExtrato(){
        String extrato = """
                -----------------------------------------------------------------------------------
                %-4s %-9s %-25s %-15s %-10s %-10s
                -----------------------------------------------------------------------------------
                """.formatted("ID", "Tipo", "Nome", "Categoria", "Valor(R$)", "Saldo(R$)");

        System.out.print(extrato);
    }

    @Override
    public int bemVindo(Titular titular) throws NomeInvalidoOuNuloException, SaldoInsuficienteException, ValorInvalidoException, CategoriaNaoDefinidaException {
        titular.menuInicial();   // Mostra o Menu
        int escolha = sc.nextInt();  // O usuário escolhe o que deseja fazer
        switch (escolha) {

            case 1: // Nova transacao - pode ser Receita(1) ou Despesa(2)

                int opcao = titular.menuTransacoes();
                if (opcao == 1) {
                    titular.getConta().extrato.add(titular.getConta().adicionarTransacao(1));//EXCEÇÃO
                } else if (opcao == 2) {
                    titular.getConta().extrato.add(titular.getConta().adicionarTransacao(2));
                }
                break;

            case 2: // Alteracao de Transacao - há varias opcoes dentro do metodo mudarTransacao ver linha 106
                System.out.println("Digite o ID da transação que você deseja alterar:");

                titular.getConta().imprimeExtrato(titular.getConta().extrato, titular);
                int id = sc.nextInt();
                int modificar = titular.menuModificacao();

                int indice = acharTransacao(id, titular.getConta().extrato);
                titular.getConta().mudarTransacao(indice, modificar, titular.getConta().extrato);
                break;

            case 3: // Remove alguma Transacao e faz a atualizacao do saldo automaticamente
                System.out.println("Digite o ID da transação que você deseja remover");
                titular.getConta().imprimeExtrato(titular.getConta().extrato, titular);

                int id2 = sc.nextInt();
                int indice2 = acharTransacao(id2,titular.getConta().extrato);
                titular.getConta().atualizaSaldoPosRemocao(titular.getConta().extrato.get(indice2));
                titular.getConta().extrato.remove(indice2);
                break;

            case 4: // Verificar saldo
                titular.menuSaldo();
                break;

            case 5: //Imprimir saldo
                titular.infoTitularExtrato(titular.getNome());
                titular.getConta().imprimeExtrato(titular.getConta().extrato, titular);
                titular.menuSaldo(1);
                break;

            default:
                System.out.println("Entrada incorreta, tente novamente!");
                break;
        }
        return escolha;
    }

}
