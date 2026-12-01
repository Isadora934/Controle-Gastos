package RegrasNegocio;

import excecoes.CategoriaNaoDefinidaException;
import excecoes.NomeInvalidoOuNuloException;
import excecoes.SaldoInsuficienteException;
import excecoes.ValorInvalidoException;
import interfaces.Menu;
import interfaces.Metodos;

import java.util.Scanner;


import static app.Main.acharTransacao;

public class Titular implements Menu, Metodos {
    private final Scanner sc;
    protected Conta conta;

    private static String nome;
    private String cpf;
    private String senha;

    private boolean possuiConta; // EXCEÇÕES
    private boolean senhaValida;
    private boolean cpfValido;

    private static String linha = "-";
    private static String linha2 = "-=";
    private static String linha3 = "_";

    public Titular(Scanner sc) {
        this.sc = sc;
        conta = new Conta(sc);
    }

    public Conta getConta() {
        return conta;
    }

    public void abrirConta() {

        // EXECEÇOES

        String menuCadastroUp = linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + """
                                      BEM VINDO AO CONTROLE DE GASTOS!
                """;

        String menuCadastroDw = """
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;

        System.out.println(menuCadastroUp);
        System.out.println("Informe seu nome: ");
        nome = sc.nextLine();
        //colocar execeção
        System.out.println("Informe seu cpf: ");
        cpf = sc.nextLine();
        //colocar execeção
        System.out.println("Crie uma senha: ");
        senha = sc.nextLine();
        //colocar execeção
        System.out.println(linha2.repeat(60) + "\n" + linha3.repeat(120) + "\n");

    }

    public void verificarCadastro(){

    }

    public String getNome() {
        return nome;
    }

    @Override
    public void menuInicial() {

        String menuInicial =  linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + """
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
        String menuTransacoes = linha3.repeat(120) + "\n" + linha2.repeat(60) + "\n" + """
                Qual é o tipo de transação que você deseja fazer?
              
                1. Receita:
                (Salario, Honorarios, Bonus, Outros)
                2. Despesa:
                (Conta, Luz, Outros)
                0. Voltar
              ___________________________________________________________________________________
              -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
              """;
        System.out.println(menuTransacoes);

        int escolha = Integer.parseInt(sc.nextLine().trim());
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
                0. Voltar
                ___________________________________________________________________________________
                -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
                """;
        System.out.println(menuRemocao);
        int escolha = sc.nextInt();
        sc.nextLine();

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
        String menuGetSaldo =linha3.repeat(120) +"\n" + """
              %-64s %12.2f
              """.formatted("SALDO FINAL", conta.getSaldo());
        System.out.println(menuGetSaldo);
    }
    public void infoTitularExtrato(String nome){
        String infoTitular = linha.repeat(120) + "\n" + linha2.repeat(20) + " " + """  
                  EXTRATO - %-15s""".formatted(nome) + linha2.repeat(27);
        System.out.println(infoTitular);
    }


    @Override
    public void infoExtrato(){
        String extrato = linha.repeat(120)+ "\n" + """
                %-4s %-9s %-25s %-25s %-15s %-15s %-11s %-7s
                """.formatted("ID", "Tipo", "Nome", "Descrição", "Categoria", "Data", "Valor(R$)", "Saldo(R$)")
                + linha.repeat(120);

        System.out.println(extrato);
    }

    @Override
    public int bemVindo(Titular titular) throws SaldoInsuficienteException, ValorInvalidoException,
            CategoriaNaoDefinidaException, NomeInvalidoOuNuloException {

        titular.menuInicial();   // Mostra o Menu
        int escolha = Integer.parseInt(sc.nextLine().trim()); // O usuário escolhe o que deseja fazer

        switch (escolha) {

            case 1: // Nova transacao - pode ser Receita(1) ou Despesa(2)

                int opcao = titular.menuTransacoes();
                if (opcao == 1) {
                    titular.getConta().extrato.add(titular.getConta().adicionarTransacao(1));

                } else if (opcao == 2) {
                    titular.getConta().extrato.add(titular.getConta().adicionarTransacao(2));
                }
                break;

            case 2: // Alteracao de Transacao - há varias opcoes dentro do metodo mudarTransacao ver linha 106
                System.out.println("Digite o ID da transação que você deseja alterar ou 0 para voltar");

                titular.getConta().imprimeExtrato(titular.getConta().extrato, titular);
                int id = sc.nextInt();
                sc.nextLine();
                if(id == 0){
                    break;
                }

                int modificar = titular.menuModificacao();

                int indice = acharTransacao(id, titular.getConta().extrato);
                titular.getConta().mudarTransacao(indice, modificar, titular.getConta().extrato);
                break;

            case 3: // Remove alguma Transacao e faz a atualizacao do saldo automaticamente
                System.out.println("Digite o ID da transação que você deseja alterar ou 0 para voltar");
                titular.getConta().imprimeExtrato(titular.getConta().extrato, titular);

                int id2 = sc.nextInt();
                sc.nextLine();
                if(id2 == 0){
                    break;
                }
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

            case 0:
                System.out.println("Até logo!");
        }
        return escolha;
    }

}
