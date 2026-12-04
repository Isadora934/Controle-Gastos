package controlegastos.menu;
import controlegastos.excecoes.*;
import controlegastos.regrasnegocio.Titular;
import controlegastos.transacoes.Transacao;

import java.math.BigDecimal;
import java.util.Scanner;

public class ControladorMenu {

    public static String menuInicial(Scanner sc) {
        MenuConsole.menuCadastroUp();
        System.out.println("Informe seu nome: ");
        String nome = sc.nextLine();
        return nome;
    }

    public static int menuPrincipal(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuPrincipal(titular);  // Mostra o Menu
        int escolha = MenuConsole.lerInteiro(sc);
        switch (escolha) {
            case 0:
                System.out.println("Até logo, " + titular.getNome() + "!");
                break;
            case 1: // Nova transacao - pode ser Receita(1) ou Despesa(2)
                if(menuNovaTransacao(titular, sc) == 0){
                    break;
                }
                break;
            case 2:
                // Verifica se .....
                if(titular.getConta().extrato.isEmpty()) {
                    System.out.println("Não é possível realizar essa ação.\n"
                            + "Faça uma nova transação e tente novamente\n");
                break;
                }
                // Alteracao de Transacao - há várias opcoes dentro do metodo mudarTransacao ver linha 106
                if(menuAlterarTransacao(titular, sc) == 0) {
                    break;
                }
                break;

            case 3: // Remove alguma Transacao e faz a atualizacao do saldo automaticamente
                // Verifica se .....
                if(titular.getConta().extrato.isEmpty()) {
                    System.out.println("Não é possível realizar essa ação."
                            + "Faça uma nova transação e tente novamente\n");
                    break;
                }
                if(menuRemoverTransacao(titular, sc) == 0){
                    break;
                }
                break;

            case 4: // Verificar saldo
                extracted(titular);
                break;

            case 5: //Imprimir EXTRATO
                // Verifica se .....
                if(titular.getConta().extrato.isEmpty()) {
                    System.out.println("Não é possível realizar essa ação."
                            + "Faça uma nova transação e tente novamente\n");
                    break;
                }
                MenuConsole.imprimirExtrato(titular);
                break;

            default:
                System.out.println("Entrada incorreta, tente novamente!");
                break;
        }
        return escolha;
    }

    private static void extracted(Titular titular) {
        MenuConsole.mostrarMenuSaldo(titular);
    }

    public static int menuNovaTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuNovaTransacoes();
        int tipo = MenuConsole.lerInteiro(sc); // 1 cria receita; 2 cria despesa; 0 volta a tela inicial
        if(tipo == 0){
            return 0;
        }

        if(tipo == 1 || tipo == 2) {

            MenuConsole.mostrarCategoria(tipo);

            int numCategoria = MenuConsole.lerInteiro(sc);

            System.out.println("Informe o nome: ");
            String nomeTransacao = sc.nextLine();

            System.out.println("Informe a descrição: ");
            String descricaoTransacao = sc.nextLine();

            System.out.println("Informe o valor: ");
            BigDecimal valorTransacao = MenuConsole.lerValor(sc);

            try {
                titular.getConta().adicionarTransacao(tipo, nomeTransacao, descricaoTransacao, numCategoria, valorTransacao);
            } catch (CategoriaNaoDefinidaException | NomeInvalidoOuNuloException | ValorInvalidoException |
                     SaldoInsuficienteException e) {

                System.out.println(e.getMessage());
            }
        }
        return tipo;
    }

    public static int menuAlterarTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuAlterarTransacao(titular.getConta().extrato);
        int id = MenuConsole.lerInteiro(sc);
        if(id == 0){
            return 0;
        }
        int indice = 0;
        try {
            indice = titular.getConta().pesquisarTransacao(id);
        } catch (TransacaoInvalidaException e){
            System.out.println(e.getMessage());
            return indice;
        }
        MenuConsole.mostraMenuEscolhaModificacao();
        int modificacao = MenuConsole.lerInteiro(sc);

        switch (modificacao) {
            case 1:
                System.out.println("Informe novo nome:");
                String nomeTransacao = sc.nextLine();
                try {
                    titular.getConta().extrato.get(indice).setNome(nomeTransacao);
                } catch (NomeInvalidoOuNuloException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 2:
                System.out.println("Informe novo valor:");
                BigDecimal valor = MenuConsole.lerValor(sc);
                try {
                    titular.getConta().extrato.get(indice).setValor(valor, titular.getConta());
                } catch (ValorInvalidoException | SaldoInsuficienteException e){

                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 3:
                System.out.println("Informe nova descricao:");
                String descricaoTransacao = sc.nextLine();
                try {
                    titular.getConta().extrato.get(indice).setDescricao(descricaoTransacao);
                } catch (NomeInvalidoOuNuloException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 4:
                System.out.println("Informe nova categoria:");
                // colocar uma verificação para mostrar o menu certo para a mudança de nova categoria
                // usar os novos menus, se quiserem, para trabalhar com if/else, e imprimir o menu "certo"
                int categoriaTransacao = MenuConsole.lerInteiro(sc);
                try {
                    titular.getConta().extrato.get(indice).setCategoria(categoriaTransacao);
                } catch (CategoriaNaoDefinidaException e){
                    System.out.println(e.getMessage());
                    break;
                }
                break;
            case 5:
               try {
                   titular.getConta().mudarTipoTransacao(titular.getConta().extrato.get(indice), indice);
               } catch (SaldoInsuficienteException e) {
                   System.out.println(e.getMessage());
               }
               break;
            default:
                System.out.println("Entrada incorreta, tente novamente!");
                break;
        }
        return modificacao;
    }

    public static int menuRemoverTransacao(Titular titular, Scanner sc) {
        MenuConsole.mostrarMenuRemoverTransacao(titular.getConta().extrato);
        int id = MenuConsole.lerInteiro(sc);
        if(id == 0){
            return 0;
        }
        try {
            titular.getConta().RemoverTransacao(id);
        } catch (TransacaoInvalidaException | SaldoInsuficienteException e){
            System.out.println(e.getMessage());
        }
        return id;

    }
}
